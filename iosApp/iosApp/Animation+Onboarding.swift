import SwiftUI

extension View {
    func onboardingCardWiggle(isActive: Bool) -> some View {
        modifier(OnboardingCardWiggle(isActive: isActive))
    }
}

private struct OnboardingCardWiggle: ViewModifier {
    let isActive: Bool
    @Environment(\.accessibilityReduceMotion) private var reduceMotion
    @Environment(\.scenePhase) private var scenePhase
    @State private var startedAt = Date()

    private var isMoving: Bool {
        isActive && !reduceMotion && scenePhase == .active
    }

    func body(content: Content) -> some View {
        TimelineView(.animation(minimumInterval: 1.0 / 30, paused: !isMoving)) { context in
            let tilt = isMoving
                ? OnboardingCardMotion.tilt(elapsed: context.date.timeIntervalSince(startedAt)) : 0
            content
                .rotationEffect(.degrees(tilt))
                .offset(x: tilt * 0.65)
        }
        .onChange(of: isMoving) { moving in
            if moving { startedAt = Date() }
        }
    }
}

private enum OnboardingCardMotion {
    // A broad wobble settles into smaller crumbs of motion, then takes a breath.
    private static let poses: [(time: Double, tilt: Double)] = [
        (0, 0), (0.5, 0), (0.85, -4), (1.3, 4),
        (1.7, -2.7), (2.05, 1.5), (2.4, 0), (4.6, 0),
    ]

    static func tilt(elapsed: TimeInterval) -> Double {
        let phase = max(0, elapsed).truncatingRemainder(dividingBy: 4.6)
        for index in 1..<poses.count where phase <= poses[index].time {
            let from = poses[index - 1]
            let to = poses[index]
            let progress = (phase - from.time) / (to.time - from.time)
            let eased = (1 - cos(progress * .pi)) / 2
            return from.tilt + (to.tilt - from.tilt) * eased
        }
        return 0
    }
}
