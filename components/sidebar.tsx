"use client"

import { Home, Car, Wrench, ShoppingCart, FileCheck, CreditCard } from "lucide-react"
import type { Screen } from "@/app/page"
import Image from "next/image"

interface SidebarProps {
  currentScreen: Screen
  onNavigate: (screen: Screen) => void
}

const navItems: { id: Screen; label: string; icon: React.ReactNode }[] = [
  { id: "home", label: "Home", icon: <Home className="h-5 w-5" /> },
  { id: "garage", label: "Garage", icon: <Car className="h-5 w-5" /> },
  { id: "workspace", label: "AR Workspace", icon: <Wrench className="h-5 w-5" /> },
  { id: "parts", label: "Parts", icon: <ShoppingCart className="h-5 w-5" /> },
  { id: "ledger", label: "Trust Ledger", icon: <FileCheck className="h-5 w-5" /> },
  { id: "pricing", label: "Subscription", icon: <CreditCard className="h-5 w-5" /> },
]

export default function Sidebar({ currentScreen, onNavigate }: SidebarProps) {
  return (
    <aside className="w-64 min-h-screen bg-sidebar border-r border-sidebar-border flex flex-col">
      <div className="p-6 border-b border-sidebar-border">
        <div className="flex items-center gap-3">
          <Image
            src="/images/logo.png"
            alt="repAIr"
            width={48}
            height={48}
            className="rounded-lg"
          />
          <div>
            <h1 className="font-bold text-sidebar-foreground">rep<span className="text-primary">AI</span>r</h1>
          </div>
        </div>
      </div>

      <nav className="flex-1 p-4 space-y-2">
        {navItems.map((item) => (
          <button
            key={item.id}
            onClick={() => onNavigate(item.id)}
            className={`w-full flex items-center gap-3 px-4 py-3 rounded-lg transition-all ${
              currentScreen === item.id
                ? "bg-sidebar-primary text-sidebar-primary-foreground"
                : "text-sidebar-foreground hover:bg-sidebar-accent hover:text-sidebar-accent-foreground"
            }`}
          >
            {item.icon}
            <span className="font-medium">{item.label}</span>
          </button>
        ))}
      </nav>

      <div className="p-4 border-t border-sidebar-border">
        <div className="bg-sidebar-accent rounded-lg p-4">
          <p className="text-sm text-sidebar-foreground font-medium">Pro Garage</p>
          <p className="text-xs text-muted-foreground mt-1">Master Mechanic Plan</p>
          <div className="mt-3 flex items-center gap-2">
            <div className="w-8 h-8 rounded-full bg-primary flex items-center justify-center text-primary-foreground text-sm font-bold">
              JD
            </div>
            <div>
              <p className="text-sm text-sidebar-foreground">John Doe</p>
              <p className="text-xs text-muted-foreground">Pro Member</p>
            </div>
          </div>
        </div>
      </div>
    </aside>
  )
}
