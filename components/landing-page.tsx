"use client"

import { useState } from "react"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card"
import { Tabs, TabsContent, TabsList, TabsTrigger } from "@/components/ui/tabs"
import { Dialog, DialogContent, DialogHeader, DialogTitle, DialogTrigger } from "@/components/ui/dialog"
import { Glasses, Wrench, Shield, Zap, Chrome } from "lucide-react"
import Image from "next/image"

interface LandingPageProps {
  onLogin: () => void
}

export default function LandingPage({ onLogin }: LandingPageProps) {
  const [authOpen, setAuthOpen] = useState(false)
  const [role, setRole] = useState<"diy" | "pro">("diy")

  const handleAuth = () => {
    setAuthOpen(false)
    onLogin()
  }

  return (
    <div className="min-h-screen bg-background">
      {/* Hero Section */}
      <section className="relative overflow-hidden">
        <div className="absolute inset-0 bg-[url('https://images.unsplash.com/photo-1486262715619-67b85e0b08d3?w=1920')] bg-cover bg-center opacity-20" />
        <div className="absolute inset-0 bg-gradient-to-b from-background/80 via-background/90 to-background" />
        
        <div className="relative">
          {/* Header */}
          <header className="flex items-center justify-between p-6 max-w-7xl mx-auto">
            <div className="flex items-center gap-3">
              <Image
                src="/images/logo.png"
                alt="repAIr"
                width={56}
                height={56}
                className="rounded-lg"
              />
              <div>
                <h1 className="font-bold text-xl text-foreground">rep<span className="text-primary">AI</span>r</h1>
              </div>
            </div>
            <Dialog open={authOpen} onOpenChange={setAuthOpen}>
              <DialogTrigger asChild>
                <Button className="bg-primary hover:bg-primary/90">
                  Get Started
                </Button>
              </DialogTrigger>
              <DialogContent className="sm:max-w-md bg-card border-border">
                <DialogHeader>
                  <DialogTitle className="text-center text-2xl">Welcome to repAIr</DialogTitle>
                </DialogHeader>
                <Tabs defaultValue="login" className="mt-4">
                  <TabsList className="grid w-full grid-cols-2 bg-muted">
                    <TabsTrigger value="login">Login</TabsTrigger>
                    <TabsTrigger value="signup">Sign Up</TabsTrigger>
                  </TabsList>
                  <TabsContent value="login" className="space-y-4 mt-4">
                    <Input type="email" placeholder="Email" className="bg-input border-border" />
                    <Input type="password" placeholder="Password" className="bg-input border-border" />
                    <Button className="w-full bg-primary" onClick={handleAuth}>
                      Login
                    </Button>
                    <div className="relative">
                      <div className="absolute inset-0 flex items-center">
                        <span className="w-full border-t border-border" />
                      </div>
                      <div className="relative flex justify-center text-xs uppercase">
                        <span className="bg-card px-2 text-muted-foreground">Or continue with</span>
                      </div>
                    </div>
                    <Button variant="outline" className="w-full border-border" onClick={handleAuth}>
                      <Chrome className="mr-2 h-4 w-4" />
                      Continue with Google
                    </Button>
                  </TabsContent>
                  <TabsContent value="signup" className="space-y-4 mt-4">
                    <Input placeholder="Full Name" className="bg-input border-border" />
                    <Input type="email" placeholder="Email" className="bg-input border-border" />
                    <Input type="password" placeholder="Password" className="bg-input border-border" />
                    <div className="space-y-2">
                      <p className="text-sm text-muted-foreground">Select your role:</p>
                      <div className="grid grid-cols-2 gap-2">
                        <Button
                          type="button"
                          variant={role === "diy" ? "default" : "outline"}
                          onClick={() => setRole("diy")}
                          className={role === "diy" ? "bg-primary" : "border-border"}
                        >
                          DIY Beginner
                        </Button>
                        <Button
                          type="button"
                          variant={role === "pro" ? "default" : "outline"}
                          onClick={() => setRole("pro")}
                          className={role === "pro" ? "bg-primary" : "border-border"}
                        >
                          Pro Garage
                        </Button>
                      </div>
                    </div>
                    <Button className="w-full bg-primary" onClick={handleAuth}>
                      Create Account
                    </Button>
                    <Button variant="outline" className="w-full border-border" onClick={handleAuth}>
                      <Chrome className="mr-2 h-4 w-4" />
                      Continue with Google
                    </Button>
                  </TabsContent>
                </Tabs>
              </DialogContent>
            </Dialog>
          </header>

          {/* Hero Content */}
          <div className="max-w-7xl mx-auto px-6 py-24 text-center">
            <div className="inline-flex items-center gap-2 px-4 py-2 rounded-full bg-primary/10 border border-primary/20 mb-6">
              <Glasses className="h-4 w-4 text-primary" />
              <span className="text-sm text-primary font-medium">YC RFS 2026</span>
            </div>
            <h2 className="text-5xl md:text-7xl font-bold text-foreground leading-tight text-balance">
              A Master Mechanic<br />
              <span className="text-primary">in Your Glasses</span>
            </h2>
            <p className="mt-6 text-xl text-muted-foreground max-w-2xl mx-auto text-pretty">
              AR-powered auto repair with AI guidance, hands-free voice control, and blockchain-verified service history. Never second-guess a repair again.
            </p>
            <div className="mt-10 flex flex-col sm:flex-row gap-4 justify-center">
              <Button size="lg" className="bg-primary hover:bg-primary/90 text-lg px-8" onClick={() => setAuthOpen(true)}>
                Start Free Trial
              </Button>
              <Button size="lg" variant="outline" className="border-border text-lg px-8">
                Watch Demo
              </Button>
            </div>
          </div>
        </div>
      </section>

      {/* Features */}
      <section className="py-24 bg-secondary/30">
        <div className="max-w-7xl mx-auto px-6">
          <h3 className="text-3xl font-bold text-center text-foreground mb-16">
            Everything you need to fix it right
          </h3>
          <div className="grid md:grid-cols-3 gap-8">
            <Card className="bg-card border-border">
              <CardHeader>
                <div className="w-12 h-12 rounded-lg bg-primary/10 flex items-center justify-center mb-4">
                  <Glasses className="h-6 w-6 text-primary" />
                </div>
                <CardTitle className="text-foreground">AR Vision</CardTitle>
                <CardDescription className="text-muted-foreground">
                  On-device computer vision identifies parts and guides repairs with visual overlays powered by Cactus Compute.
                </CardDescription>
              </CardHeader>
            </Card>
            <Card className="bg-card border-border">
              <CardHeader>
                <div className="w-12 h-12 rounded-lg bg-accent/10 flex items-center justify-center mb-4">
                  <Zap className="h-6 w-6 text-accent" />
                </div>
                <CardTitle className="text-foreground">VoiceOS</CardTitle>
                <CardDescription className="text-muted-foreground">
                  Hands-free operation with natural language commands. Ask questions, confirm steps, and navigate without touching your phone.
                </CardDescription>
              </CardHeader>
            </Card>
            <Card className="bg-card border-border">
              <CardHeader>
                <div className="w-12 h-12 rounded-lg bg-primary/10 flex items-center justify-center mb-4">
                  <Shield className="h-6 w-6 text-primary" />
                </div>
                <CardTitle className="text-foreground">Trust Ledger</CardTitle>
                <CardDescription className="text-muted-foreground">
                  Blockchain-verified repair history increases resale value with tamper-proof service records and NFT certificates.
                </CardDescription>
              </CardHeader>
            </Card>
          </div>
        </div>
      </section>

      {/* Stats */}
      <section className="py-24 border-t border-border">
        <div className="max-w-7xl mx-auto px-6">
          <div className="grid grid-cols-2 md:grid-cols-4 gap-8 text-center">
            <div>
              <p className="text-4xl font-bold text-primary">50K+</p>
              <p className="text-muted-foreground mt-2">Repairs Completed</p>
            </div>
            <div>
              <p className="text-4xl font-bold text-primary">$2.3M</p>
              <p className="text-muted-foreground mt-2">Saved in Labor</p>
            </div>
            <div>
              <p className="text-4xl font-bold text-primary">98%</p>
              <p className="text-muted-foreground mt-2">Success Rate</p>
            </div>
            <div>
              <p className="text-4xl font-bold text-primary">4.9</p>
              <p className="text-muted-foreground mt-2">App Store Rating</p>
            </div>
          </div>
        </div>
      </section>

      {/* Footer */}
      <footer className="py-8 border-t border-border">
        <div className="max-w-7xl mx-auto px-6 flex flex-col md:flex-row items-center justify-between gap-4">
          <div className="flex items-center gap-2">
            <Image src="/images/logo.png" alt="repAIr" width={32} height={32} className="rounded" />
            <span className="text-muted-foreground text-sm">© 2026 repAIr. All rights reserved.</span>
          </div>
          <div className="flex gap-6">
            <a href="#" className="text-muted-foreground hover:text-foreground text-sm">Privacy</a>
            <a href="#" className="text-muted-foreground hover:text-foreground text-sm">Terms</a>
            <a href="#" className="text-muted-foreground hover:text-foreground text-sm">Contact</a>
          </div>
        </div>
      </footer>
    </div>
  )
}
