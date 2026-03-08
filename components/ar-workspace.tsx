"use client"

import { useState } from "react"
import { Button } from "@/components/ui/button"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Input } from "@/components/ui/input"
import { Mic, MicOff, Send, ChevronRight, CheckCircle, Target, Glasses, Smartphone, Wifi, WifiOff, BluetoothSearching, Check } from "lucide-react"
import type { Screen } from "@/app/page"

interface Message {
  id: string
  role: "user" | "assistant"
  content: string
}

interface ARWorkspaceProps {
  onNavigate: (screen: Screen) => void
}

type ConnectionMode = "glasses" | "phone" | null

export default function ARWorkspace({ onNavigate }: ARWorkspaceProps) {
  const [connectionMode, setConnectionMode] = useState<ConnectionMode>(null)
  const [isConnecting, setIsConnecting] = useState(false)
  const [isConnected, setIsConnected] = useState(false)
  
  const [messages, setMessages] = useState<Message[]>([
    {
      id: "1",
      role: "assistant",
      content: "Hello! I'm your repAIr AI assistant. I've detected you're working on your 2018 Ford F-150. I can see the engine bay clearly. What would you like to diagnose or repair today?"
    }
  ])
  const [input, setInput] = useState("")
  const [isListening, setIsListening] = useState(false)
  const [currentStep, setCurrentStep] = useState(1)
  const [targetPulsing] = useState(true)

  const repairSteps = [
    { step: 1, title: "Locate the brake fluid reservoir", completed: true },
    { step: 2, title: "Check fluid level against MIN/MAX markers", completed: true },
    { step: 3, title: "Inspect brake pads through wheel spokes", completed: false, current: true },
    { step: 4, title: "Measure pad thickness (min 3mm)", completed: false },
    { step: 5, title: "Order replacement parts if needed", completed: false },
  ]

  const handleConnect = (mode: ConnectionMode) => {
    setConnectionMode(mode)
    setIsConnecting(true)
    
    // Simulate connection process
    setTimeout(() => {
      setIsConnecting(false)
      setIsConnected(true)
    }, 2000)
  }

  const handleSend = () => {
    if (!input.trim()) return
    
    const userMessage: Message = {
      id: Date.now().toString(),
      role: "user",
      content: input
    }
    
    setMessages(prev => [...prev, userMessage])
    setInput("")

    setTimeout(() => {
      const aiResponse: Message = {
        id: (Date.now() + 1).toString(),
        role: "assistant",
        content: "I see. Looking at the brake pads now through the AR overlay. The front left pad shows approximately 4mm remaining - still within safe range but approaching replacement time. Would you like me to find replacement parts? I can show you OEM vs aftermarket options with pricing."
      }
      setMessages(prev => [...prev, aiResponse])
    }, 1000)
  }

  const handleNextStep = () => {
    if (currentStep < 5) {
      setCurrentStep(prev => prev + 1)
      
      if (currentStep === 4) {
        const aiMessage: Message = {
          id: Date.now().toString(),
          role: "assistant",
          content: "Great work! Based on my analysis, your front brake pads need replacement. I've found the best options from our Parts Marketplace powered by Blaxel Agent. Would you like to order now? I found OEM pads at $89.99 with next-day delivery."
        }
        setMessages(prev => [...prev, aiMessage])
      }
    }
  }

  // Connection Selection Screen
  if (!isConnected) {
    return (
      <div className="h-screen flex items-center justify-center bg-gradient-to-br from-background via-secondary/20 to-background p-8">
        <div className="max-w-2xl w-full">
          <div className="text-center mb-10">
            <h1 className="text-3xl font-bold text-foreground mb-3">Connect Your Device</h1>
            <p className="text-muted-foreground">
              Choose how you want to experience repAIr AR
            </p>
          </div>

          <div className="grid md:grid-cols-2 gap-6">
            {/* SmartGlass Option */}
            <Card 
              className={`bg-card border-2 transition-all cursor-pointer hover:border-primary ${
                connectionMode === "glasses" ? "border-primary ring-2 ring-primary/20" : "border-border"
              }`}
              onClick={() => !isConnecting && setConnectionMode("glasses")}
            >
              <CardContent className="p-8 text-center">
                <div className="w-20 h-20 mx-auto rounded-2xl bg-primary/10 flex items-center justify-center mb-6">
                  <Glasses className="h-10 w-10 text-primary" />
                </div>
                <h3 className="text-xl font-bold text-foreground mb-2">repAIr AR Glasses</h3>
                <p className="text-muted-foreground text-sm mb-6">
                  Full hands-free AR experience with spatial overlays and voice control
                </p>
                <div className="space-y-2 text-left mb-6">
                  <div className="flex items-center gap-2 text-sm text-foreground">
                    <Check className="h-4 w-4 text-primary" />
                    <span>Hands-free AR overlays</span>
                  </div>
                  <div className="flex items-center gap-2 text-sm text-foreground">
                    <Check className="h-4 w-4 text-primary" />
                    <span>VoiceOS enabled</span>
                  </div>
                  <div className="flex items-center gap-2 text-sm text-foreground">
                    <Check className="h-4 w-4 text-primary" />
                    <span>Real-time component detection</span>
                  </div>
                </div>
                <Button 
                  className="w-full bg-primary hover:bg-primary/90"
                  onClick={(e) => {
                    e.stopPropagation()
                    handleConnect("glasses")
                  }}
                  disabled={isConnecting}
                >
                  {isConnecting && connectionMode === "glasses" ? (
                    <>
                      <BluetoothSearching className="h-4 w-4 mr-2 animate-pulse" />
                      Connecting...
                    </>
                  ) : (
                    <>
                      <Wifi className="h-4 w-4 mr-2" />
                      Connect Glasses
                    </>
                  )}
                </Button>
              </CardContent>
            </Card>

            {/* Phone Option */}
            <Card 
              className={`bg-card border-2 transition-all cursor-pointer hover:border-accent ${
                connectionMode === "phone" ? "border-accent ring-2 ring-accent/20" : "border-border"
              }`}
              onClick={() => !isConnecting && setConnectionMode("phone")}
            >
              <CardContent className="p-8 text-center">
                <div className="w-20 h-20 mx-auto rounded-2xl bg-accent/10 flex items-center justify-center mb-6">
                  <Smartphone className="h-10 w-10 text-accent" />
                </div>
                <h3 className="text-xl font-bold text-foreground mb-2">Smartphone Mode</h3>
                <p className="text-muted-foreground text-sm mb-6">
                  Use your phone camera as the AR viewer with on-screen guidance
                </p>
                <div className="space-y-2 text-left mb-6">
                  <div className="flex items-center gap-2 text-sm text-foreground">
                    <Check className="h-4 w-4 text-accent" />
                    <span>No additional hardware</span>
                  </div>
                  <div className="flex items-center gap-2 text-sm text-foreground">
                    <Check className="h-4 w-4 text-accent" />
                    <span>Camera-based AR</span>
                  </div>
                  <div className="flex items-center gap-2 text-sm text-foreground">
                    <Check className="h-4 w-4 text-accent" />
                    <span>Chat-based AI assistance</span>
                  </div>
                </div>
                <Button 
                  variant="outline"
                  className="w-full border-accent text-accent hover:bg-accent/10"
                  onClick={(e) => {
                    e.stopPropagation()
                    handleConnect("phone")
                  }}
                  disabled={isConnecting}
                >
                  {isConnecting && connectionMode === "phone" ? (
                    <>
                      <BluetoothSearching className="h-4 w-4 mr-2 animate-pulse" />
                      Starting...
                    </>
                  ) : (
                    <>
                      <Smartphone className="h-4 w-4 mr-2" />
                      Use Phone Camera
                    </>
                  )}
                </Button>
              </CardContent>
            </Card>
          </div>

          {/* Connection Status */}
          {isConnecting && (
            <Card className="mt-8 bg-card/80 backdrop-blur-sm border-primary/30">
              <CardContent className="p-6">
                <div className="flex items-center justify-center gap-4">
                  <div className="relative">
                    <div className="w-12 h-12 rounded-full border-4 border-primary/30 border-t-primary animate-spin" />
                  </div>
                  <div>
                    <p className="font-semibold text-foreground">
                      {connectionMode === "glasses" ? "Searching for repAIr Glasses..." : "Initializing camera..."}
                    </p>
                    <p className="text-sm text-muted-foreground">
                      {connectionMode === "glasses" ? "Make sure your glasses are powered on and nearby" : "Allow camera access when prompted"}
                    </p>
                  </div>
                </div>
              </CardContent>
            </Card>
          )}

          {/* Skip Option */}
          <div className="text-center mt-8">
            <Button 
              variant="ghost" 
              className="text-muted-foreground hover:text-foreground"
              onClick={() => setIsConnected(true)}
            >
              <WifiOff className="h-4 w-4 mr-2" />
              Continue without device (Demo Mode)
            </Button>
          </div>
        </div>
      </div>
    )
  }

  return (
    <div className="h-screen flex flex-col lg:flex-row">
      {/* AR Vision Area */}
      <div className="flex-1 relative bg-gradient-to-br from-background to-secondary/30 overflow-hidden">
        {/* Simulated Engine View */}
        <div 
          className="absolute inset-0 bg-cover bg-center opacity-60"
          style={{
            backgroundImage: "url('https://images.unsplash.com/photo-1486262715619-67b85e0b08d3?w=1200')"
          }}
        />
        
        {/* AR Overlay */}
        <div className="absolute inset-0 bg-gradient-to-t from-background via-transparent to-transparent" />
        
        {/* AR Target Circle */}
        <div className="absolute top-1/3 left-1/2 -translate-x-1/2 -translate-y-1/2">
          <div className={`relative ${targetPulsing ? "animate-pulse" : ""}`}>
            <div className="w-32 h-32 rounded-full border-2 border-accent opacity-80" />
            <div className="absolute inset-4 rounded-full border-2 border-accent" />
            <div className="absolute inset-0 flex items-center justify-center">
              <div className="w-4 h-4 rounded-full bg-accent shadow-lg shadow-accent/50" />
            </div>
            <div className="absolute -top-8 left-1/2 -translate-x-1/2">
              <Target className="h-6 w-6 text-accent" />
            </div>
          </div>
          <div className="absolute top-full mt-4 left-1/2 -translate-x-1/2 whitespace-nowrap">
            <div className="bg-background/80 backdrop-blur-sm border border-accent rounded-lg px-4 py-2">
              <p className="text-accent font-medium text-sm">Brake Caliper - Front Left</p>
              <p className="text-muted-foreground text-xs">Tap to inspect - 4mm pad remaining</p>
            </div>
          </div>
        </div>

        {/* Glassmorphism Overlays */}
        <div className="absolute top-4 left-4 right-4 flex flex-wrap gap-4">
          {/* Vehicle Info */}
          <div className="bg-background/60 backdrop-blur-md border border-border rounded-xl px-4 py-3">
            <p className="text-xs text-muted-foreground">Active Vehicle</p>
            <p className="font-semibold text-foreground">2018 Ford F-150</p>
          </div>
          {/* Connection Status */}
          <div className="bg-background/60 backdrop-blur-md border border-primary/50 rounded-xl px-4 py-3 flex items-center gap-2">
            {connectionMode === "glasses" ? (
              <Glasses className="h-4 w-4 text-primary" />
            ) : (
              <Smartphone className="h-4 w-4 text-accent" />
            )}
            <span className="text-sm text-foreground">
              {connectionMode === "glasses" ? "AR Glasses" : "Phone Camera"} Connected
            </span>
            <div className="w-2 h-2 rounded-full bg-green-500 animate-pulse" />
          </div>
          {/* Voice Status */}
          <div className={`bg-background/60 backdrop-blur-md border rounded-xl px-4 py-3 flex items-center gap-2 ${isListening ? "border-primary" : "border-border"}`}>
            {isListening ? (
              <Mic className="h-4 w-4 text-primary animate-pulse" />
            ) : (
              <MicOff className="h-4 w-4 text-muted-foreground" />
            )}
            <span className="text-sm text-foreground">VoiceOS {isListening ? "Listening..." : "Ready"}</span>
          </div>
        </div>

        {/* Step Progress */}
        <div className="absolute bottom-4 left-4 right-4">
          <Card className="bg-background/80 backdrop-blur-md border-border">
            <CardContent className="p-4">
              <div className="flex items-center justify-between mb-4">
                <h3 className="font-semibold text-foreground">Repair Progress</h3>
                <span className="text-sm text-muted-foreground">Step {currentStep} of 5</span>
              </div>
              <div className="space-y-2">
                {repairSteps.map((step, i) => (
                  <div 
                    key={step.step}
                    className={`flex items-center gap-3 p-2 rounded-lg transition-all ${
                      i + 1 === currentStep ? "bg-primary/10" : ""
                    }`}
                  >
                    {i + 1 < currentStep ? (
                      <CheckCircle className="h-5 w-5 text-green-500 shrink-0" />
                    ) : i + 1 === currentStep ? (
                      <div className="w-5 h-5 rounded-full border-2 border-primary flex items-center justify-center shrink-0">
                        <div className="w-2 h-2 rounded-full bg-primary" />
                      </div>
                    ) : (
                      <div className="w-5 h-5 rounded-full border-2 border-muted-foreground/30 shrink-0" />
                    )}
                    <span className={`text-sm ${
                      i + 1 <= currentStep ? "text-foreground" : "text-muted-foreground"
                    }`}>
                      {step.title}
                    </span>
                  </div>
                ))}
              </div>
              <div className="flex gap-3 mt-4">
                <Button 
                  className="flex-1 bg-primary hover:bg-primary/90"
                  onClick={handleNextStep}
                  disabled={currentStep >= 5}
                >
                  <ChevronRight className="h-4 w-4 mr-2" />
                  {currentStep === 4 ? "Complete & Find Parts" : "Next Step"}
                </Button>
                {currentStep >= 4 && (
                  <Button 
                    variant="outline" 
                    className="border-accent text-accent hover:bg-accent/10"
                    onClick={() => onNavigate("parts")}
                  >
                    View Parts
                  </Button>
                )}
              </div>
            </CardContent>
          </Card>
        </div>
      </div>

      {/* AI Chat Panel */}
      <div className="w-full lg:w-96 border-l border-border bg-card flex flex-col">
        <CardHeader className="border-b border-border">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-3">
              <div className="w-10 h-10 rounded-full bg-primary/20 flex items-center justify-center">
                <div className="w-6 h-6 rounded-full bg-primary flex items-center justify-center">
                  <span className="text-xs font-bold text-primary-foreground">AI</span>
                </div>
              </div>
              <div>
                <CardTitle className="text-lg">repAIr Agent</CardTitle>
                <p className="text-xs text-muted-foreground">Powered by Cactus Compute</p>
              </div>
            </div>
            <Button
              variant="ghost"
              size="icon"
              className={`rounded-full ${isListening ? "bg-primary text-primary-foreground" : ""}`}
              onClick={() => setIsListening(!isListening)}
            >
              {isListening ? <Mic className="h-5 w-5" /> : <MicOff className="h-5 w-5" />}
            </Button>
          </div>
          
          {isListening && (
            <div className="flex items-center justify-center gap-1 h-8 mt-2">
              {[...Array(12)].map((_, i) => (
                <div
                  key={i}
                  className="w-1 bg-primary rounded-full animate-pulse"
                  style={{
                    height: `${Math.random() * 20 + 10}px`,
                    animationDelay: `${i * 0.1}s`,
                    animationDuration: "0.5s"
                  }}
                />
              ))}
            </div>
          )}
        </CardHeader>

        {/* Messages */}
        <div className="flex-1 overflow-y-auto p-4 space-y-4">
          {messages.map((message) => (
            <div
              key={message.id}
              className={`flex ${message.role === "user" ? "justify-end" : "justify-start"}`}
            >
              <div
                className={`max-w-[85%] rounded-2xl px-4 py-3 ${
                  message.role === "user"
                    ? "bg-primary text-primary-foreground"
                    : "bg-secondary text-foreground"
                }`}
              >
                <p className="text-sm leading-relaxed">{message.content}</p>
              </div>
            </div>
          ))}
        </div>

        {/* Input */}
        <div className="p-4 border-t border-border">
          <div className="flex gap-2">
            <Input
              placeholder="Ask repAIr anything..."
              value={input}
              onChange={(e) => setInput(e.target.value)}
              onKeyDown={(e) => e.key === "Enter" && handleSend()}
              className="bg-input border-border"
            />
            <Button 
              size="icon" 
              className="bg-primary hover:bg-primary/90 shrink-0"
              onClick={handleSend}
            >
              <Send className="h-4 w-4" />
            </Button>
          </div>
          <p className="text-xs text-muted-foreground text-center mt-2">
            Say "Hey repAIr" for hands-free mode
          </p>
        </div>
      </div>
    </div>
  )
}
