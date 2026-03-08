"use client"

import { useEffect, useState } from "react"
import { Button } from "@/components/ui/button"
import { Download, X, Smartphone } from "lucide-react"

interface BeforeInstallPromptEvent extends Event {
  prompt: () => Promise<void>
  userChoice: Promise<{ outcome: "accepted" | "dismissed" }>
}

export default function PWAProvider({ children }: { children: React.ReactNode }) {
  const [deferredPrompt, setDeferredPrompt] = useState<BeforeInstallPromptEvent | null>(null)
  const [showInstallBanner, setShowInstallBanner] = useState(false)
  const [isIOS, setIsIOS] = useState(false)
  const [isStandalone, setIsStandalone] = useState(false)
  const [isDismissed, setIsDismissed] = useState(true) // Default true to prevent flash

  useEffect(() => {
    // Check if dismissed from localStorage
    const dismissed = localStorage.getItem("pwa-banner-dismissed") === "true"
    setIsDismissed(dismissed)

    // Register service worker
    if ("serviceWorker" in navigator) {
      navigator.serviceWorker
        .register("/sw.js")
        .then((registration) => {
          console.log("SW registered:", registration.scope)
        })
        .catch((error) => {
          console.log("SW registration failed:", error)
        })
    }

    // Check if already installed
    const standalone = window.matchMedia("(display-mode: standalone)").matches
    setIsStandalone(standalone)

    // Check if iOS
    const ios = /iPad|iPhone|iPod/.test(navigator.userAgent)
    setIsIOS(ios)

    // Listen for install prompt
    const handleBeforeInstall = (e: Event) => {
      e.preventDefault()
      setDeferredPrompt(e as BeforeInstallPromptEvent)
      setShowInstallBanner(true)
    }

    window.addEventListener("beforeinstallprompt", handleBeforeInstall)

    return () => {
      window.removeEventListener("beforeinstallprompt", handleBeforeInstall)
    }
  }, [])

  const handleInstall = async () => {
    if (!deferredPrompt) return

    deferredPrompt.prompt()
    const { outcome } = await deferredPrompt.userChoice

    if (outcome === "accepted") {
      setShowInstallBanner(false)
    }
    setDeferredPrompt(null)
  }

  const handleDismiss = () => {
    setShowInstallBanner(false)
    setIsDismissed(true)
    localStorage.setItem("pwa-banner-dismissed", "true")
  }

  // Don't show banner if already installed or dismissed
  const shouldShowBanner = !isStandalone && !isDismissed

  return (
    <>
      {children}
      
      {/* Install Banner for Android/Desktop */}
      {shouldShowBanner && showInstallBanner && !isIOS && (
        <div className="fixed bottom-0 left-0 right-0 z-50 p-4 bg-card border-t border-border safe-area-inset-bottom">
          <div className="max-w-md mx-auto flex items-center gap-4">
            <div className="flex-shrink-0 w-12 h-12 bg-primary/10 rounded-xl flex items-center justify-center">
              <Smartphone className="w-6 h-6 text-primary" />
            </div>
            <div className="flex-1 min-w-0">
              <p className="font-semibold text-foreground text-sm">Install repAIr</p>
              <p className="text-xs text-muted-foreground">Add to home screen for faster access</p>
            </div>
            <div className="flex items-center gap-2">
              <Button
                variant="ghost"
                size="icon"
                onClick={handleDismiss}
                className="h-8 w-8"
              >
                <X className="w-4 h-4" />
              </Button>
              <Button
                onClick={handleInstall}
                size="sm"
                className="gap-1.5"
              >
                <Download className="w-4 h-4" />
                Install
              </Button>
            </div>
          </div>
        </div>
      )}

      {/* iOS Install Instructions */}
      {shouldShowBanner && isIOS && (
        <div className="fixed bottom-0 left-0 right-0 z-50 p-4 bg-card border-t border-border safe-area-inset-bottom">
          <div className="max-w-md mx-auto">
            <div className="flex items-start gap-3">
              <div className="flex-shrink-0 w-10 h-10 bg-primary/10 rounded-xl flex items-center justify-center">
                <Smartphone className="w-5 h-5 text-primary" />
              </div>
              <div className="flex-1">
                <p className="font-semibold text-foreground text-sm mb-1">Install SmartFix Auto</p>
                <p className="text-xs text-muted-foreground">
                  Tap the share button 
                  <svg className="inline-block w-4 h-4 mx-1" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                    <path d="M4 12v8a2 2 0 002 2h12a2 2 0 002-2v-8M16 6l-4-4-4 4M12 2v13"/>
                  </svg>
                  then "Add to Home Screen"
                </p>
              </div>
              <Button
                variant="ghost"
                size="icon"
                onClick={handleDismiss}
                className="h-8 w-8 -mt-1"
              >
                <X className="w-4 h-4" />
              </Button>
            </div>
          </div>
        </div>
      )}
    </>
  )
}
