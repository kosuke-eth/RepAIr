"use client"

import { useState } from "react"
import Sidebar from "@/components/sidebar"
import LandingPage from "@/components/landing-page"
import VehicleGarage from "@/components/vehicle-garage"
import Pricing from "@/components/pricing"
import ARWorkspace from "@/components/ar-workspace"
import PartsMarketplace from "@/components/parts-marketplace"
import TrustLedger from "@/components/trust-ledger"

export type Screen = "home" | "garage" | "workspace" | "parts" | "ledger" | "pricing"

export default function Home() {
  const [currentScreen, setCurrentScreen] = useState<Screen>("home")
  const [isAuthenticated, setIsAuthenticated] = useState(false)

  const handleNavigate = (screen: Screen) => {
    setCurrentScreen(screen)
  }

  const handleLogin = () => {
    setIsAuthenticated(true)
    setCurrentScreen("garage")
  }

  if (!isAuthenticated && currentScreen === "home") {
    return <LandingPage onLogin={handleLogin} />
  }

  return (
    <div className="flex min-h-screen bg-background">
      <Sidebar currentScreen={currentScreen} onNavigate={handleNavigate} />
      <main className="flex-1 overflow-auto">
        {currentScreen === "home" && <LandingPage onLogin={handleLogin} />}
        {currentScreen === "garage" && <VehicleGarage />}
        {currentScreen === "pricing" && <Pricing />}
        {currentScreen === "workspace" && <ARWorkspace onNavigate={handleNavigate} />}
        {currentScreen === "parts" && <PartsMarketplace />}
        {currentScreen === "ledger" && <TrustLedger />}
      </main>
    </div>
  )
}
