import RecipeComposeShared
import SwiftUI

extension Animation {
    static var crumbtrailSplashEntrance: Animation {
        easeInOut(duration: Double(SplashTiming.shared.entranceMillis) / 1_000)
    }

    static var crumbtrailSplashExit: Animation {
        easeInOut(duration: Double(SplashTiming.shared.fadeMillis) / 1_000)
    }

    static let onboardingToWelcome = easeInOut(duration: 0.32)
    static let onboardingPageChange = easeInOut(duration: 0.24)
    static let welcomeToRecipes = easeInOut(duration: 0.32)

    static let exploreLoadingExit = easeOut(duration: 0.18)
    static let trailMilestoneFade = easeIn(duration: TrailMilestoneTiming.fadeSeconds)
    static let trailMilestoneRestore = easeOut(duration: 0.22)
    static let crumbButtonPress = easeOut(duration: 0.12)
    static let trailStampBannerEntrance = easeOut(duration: 0.22)
    static let trailStampBannerExit = easeOut(duration: 0.32)
    static let recipeDetailDisclosure = easeOut(duration: 0.18)
    static let recipePhotoReveal = easeOut(duration: 0.22)
}

extension AnyTransition {
    static func trailStampBanner(reduceMotion: Bool) -> AnyTransition {
        reduceMotion ? .opacity : .opacity.combined(with: .scale(scale: 0.94))
    }

    static func recipeDetailDisclosure(reduceMotion: Bool) -> AnyTransition {
        reduceMotion ? .identity : .opacity
    }
}

extension TimelineSchedule where Self == AnimationTimelineSchedule {
    static func crumbLoadingFrames(paused: Bool) -> Self {
        .animation(minimumInterval: 1.0 / 30, paused: paused)
    }
}

enum TrailMilestoneTiming {
    private static let fadeMilliseconds = 160

    static let visibleDuration = Duration.milliseconds(650)
    static let fadeDuration = Duration.milliseconds(fadeMilliseconds)
    static let fadeSeconds = Double(fadeMilliseconds) / 1_000
}

enum TrailStampBannerTiming {
    static let visibleDuration = Duration.milliseconds(3_200)
}

enum CrumbLoadingMotion {
    static func rotation(at date: Date, reduceMotion: Bool) -> Angle {
        guard !reduceMotion else { return .zero }
        let phase = date.timeIntervalSinceReferenceDate.truncatingRemainder(dividingBy: 1.23)
        let angle = phase < 0.81 ? -12 * sin(phase / 0.81 * 2 * .pi) : 0
        return .degrees(angle)
    }
}
