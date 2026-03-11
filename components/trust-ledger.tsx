"use client"

import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card"
import { Badge } from "@/components/ui/badge"
import { Button } from "@/components/ui/button"
import { Shield, CheckCircle, ExternalLink, FileText, Award, TrendingUp, Clock, Wrench, Hash } from "lucide-react"

interface RepairLog {
  id: string
  date: string
  title: string
  description: string
  parts: string[]
  mechanic: string
  nftHash: string
  verified: boolean
  category: "maintenance" | "repair" | "upgrade"
  mileage: string
}

const repairLogs: RepairLog[] = [
  {
    id: "1",
    date: "2026-02-15",
    title: "Front Brake Pad Replacement",
    description: "Replaced front brake pads due to wear. Rotors inspected and within spec.",
    parts: ["Motorcraft Brake Pads (OEM)", "Brake Fluid Top-up"],
    mechanic: "repAIr AI + Self",
    nftHash: "0x7a3b...f429",
    verified: true,
    category: "maintenance",
    mileage: "45,230"
  },
  {
    id: "2",
    date: "2026-01-08",
    title: "Oil Change & Filter",
    description: "Synthetic oil change with OEM filter. All fluid levels checked.",
    parts: ["Mobil 1 Synthetic 5W-30", "Motorcraft Oil Filter"],
    mechanic: "repAIr AI + Self",
    nftHash: "0x9c4d...a821",
    verified: true,
    category: "maintenance",
    mileage: "43,500"
  },
  {
    id: "3",
    date: "2025-11-22",
    title: "Spark Plug Replacement",
    description: "Replaced all 6 spark plugs. Engine running smoother with improved fuel efficiency.",
    parts: ["NGK Iridium Spark Plugs (x6)"],
    mechanic: "repAIr AI + Self",
    nftHash: "0x2f8e...c315",
    verified: true,
    category: "maintenance",
    mileage: "41,200"
  },
  {
    id: "4",
    date: "2025-09-15",
    title: "Air Filter Replacement",
    description: "Replaced engine air filter. Cabin air filter also replaced.",
    parts: ["K&N High-Flow Air Filter", "Cabin Air Filter"],
    mechanic: "repAIr AI + Self",
    nftHash: "0x5d1a...e902",
    verified: true,
    category: "maintenance",
    mileage: "38,800"
  },
  {
    id: "5",
    date: "2025-07-03",
    title: "Transmission Fluid Service",
    description: "Full transmission fluid flush and replacement with OEM fluid.",
    parts: ["Mercon ULV Transmission Fluid (12qt)"],
    mechanic: "Pro Garage - Mike's Auto",
    nftHash: "0x8b6c...d714",
    verified: true,
    category: "maintenance",
    mileage: "35,000"
  },
]

const categoryStyles = {
  maintenance: { bg: "bg-primary/10", text: "text-primary", label: "Maintenance" },
  repair: { bg: "bg-accent/10", text: "text-accent", label: "Repair" },
  upgrade: { bg: "bg-green-500/10", text: "text-green-500", label: "Upgrade" },
}

export default function TrustLedger() {
  return (
    <div className="p-8">
      <div className="max-w-5xl mx-auto">
        {/* Header */}
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-foreground">Trust Ledger</h1>
          <p className="text-muted-foreground mt-1">
            Blockchain-verified repair history for your 2018 Ford F-150
          </p>
        </div>

        {/* Value Stats */}
        <div className="grid grid-cols-2 md:grid-cols-4 gap-4 mb-8">
          <Card className="bg-card border-border">
            <CardContent className="p-4">
              <div className="flex items-center gap-3">
                <div className="w-10 h-10 rounded-lg bg-green-500/10 flex items-center justify-center">
                  <TrendingUp className="h-5 w-5 text-green-500" />
                </div>
                <div>
                  <p className="text-xs text-muted-foreground">Est. Value Increase</p>
                  <p className="text-xl font-bold text-green-500">+$2,400</p>
                </div>
              </div>
            </CardContent>
          </Card>
          <Card className="bg-card border-border">
            <CardContent className="p-4">
              <div className="flex items-center gap-3">
                <div className="w-10 h-10 rounded-lg bg-primary/10 flex items-center justify-center">
                  <FileText className="h-5 w-5 text-primary" />
                </div>
                <div>
                  <p className="text-xs text-muted-foreground">Total Records</p>
                  <p className="text-xl font-bold text-foreground">{repairLogs.length}</p>
                </div>
              </div>
            </CardContent>
          </Card>
          <Card className="bg-card border-border">
            <CardContent className="p-4">
              <div className="flex items-center gap-3">
                <div className="w-10 h-10 rounded-lg bg-accent/10 flex items-center justify-center">
                  <Shield className="h-5 w-5 text-accent" />
                </div>
                <div>
                  <p className="text-xs text-muted-foreground">Verified</p>
                  <p className="text-xl font-bold text-foreground">100%</p>
                </div>
              </div>
            </CardContent>
          </Card>
          <Card className="bg-card border-border">
            <CardContent className="p-4">
              <div className="flex items-center gap-3">
                <div className="w-10 h-10 rounded-lg bg-primary/10 flex items-center justify-center">
                  <Award className="h-5 w-5 text-primary" />
                </div>
                <div>
                  <p className="text-xs text-muted-foreground">Trust Score</p>
                  <p className="text-xl font-bold text-foreground">98/100</p>
                </div>
              </div>
            </CardContent>
          </Card>
        </div>

        {/* NFT Certificate Card */}
        <Card className="bg-gradient-to-br from-primary/10 via-card to-accent/10 border-primary/30 mb-8">
          <CardContent className="p-6">
            <div className="flex flex-col md:flex-row items-start md:items-center justify-between gap-4">
              <div className="flex items-center gap-4">
                <div className="w-16 h-16 rounded-xl bg-primary/20 flex items-center justify-center">
                  <Award className="h-8 w-8 text-primary" />
                </div>
                <div>
                  <h3 className="font-bold text-lg text-foreground">repAIr Certified Vehicle</h3>
                  <p className="text-muted-foreground">NFT Certificate #RA-2026-00847</p>
                  <p className="text-sm text-primary mt-1">All repairs verified on-chain</p>
                </div>
              </div>
              <div className="flex gap-3">
                <Button variant="outline" className="border-primary text-primary hover:bg-primary/10">
                  <ExternalLink className="h-4 w-4 mr-2" />
                  View on OpenSea
                </Button>
                <Button className="bg-primary hover:bg-primary/90">
                  Share Certificate
                </Button>
              </div>
            </div>
          </CardContent>
        </Card>

        {/* Timeline */}
        <div className="space-y-4">
          <h2 className="text-xl font-semibold text-foreground">Repair History</h2>
          
          <div className="relative">
            {/* Timeline line */}
            <div className="absolute left-6 top-0 bottom-0 w-px bg-border" />
            
            {repairLogs.map((log, index) => (
              <div key={log.id} className="relative pl-16 pb-8">
                {/* Timeline dot */}
                <div className="absolute left-4 w-5 h-5 rounded-full bg-primary border-4 border-background" />
                
                <Card className="bg-card border-border hover:border-primary/50 transition-colors">
                  <CardContent className="p-6">
                    <div className="flex flex-col md:flex-row md:items-start justify-between gap-4">
                      <div className="flex-1">
                        <div className="flex items-center gap-3 mb-2">
                          <Badge className={`${categoryStyles[log.category].bg} ${categoryStyles[log.category].text} border-0`}>
                            {categoryStyles[log.category].label}
                          </Badge>
                          {log.verified && (
                            <Badge variant="outline" className="border-green-500/50 text-green-500 gap-1">
                              <CheckCircle className="h-3 w-3" />
                              Verified
                            </Badge>
                          )}
                        </div>
                        <h3 className="text-lg font-semibold text-foreground">{log.title}</h3>
                        <p className="text-muted-foreground mt-1">{log.description}</p>
                        
                        {/* Parts */}
                        <div className="mt-4">
                          <p className="text-xs text-muted-foreground mb-2">Parts Used:</p>
                          <div className="flex flex-wrap gap-2">
                            {log.parts.map((part, i) => (
                              <Badge key={i} variant="secondary" className="bg-secondary text-secondary-foreground">
                                {part}
                              </Badge>
                            ))}
                          </div>
                        </div>

                        {/* Meta info */}
                        <div className="flex flex-wrap items-center gap-4 mt-4 text-sm text-muted-foreground">
                          <div className="flex items-center gap-1">
                            <Clock className="h-4 w-4" />
                            <span>{new Date(log.date).toLocaleDateString("en-US", { year: "numeric", month: "short", day: "numeric" })}</span>
                          </div>
                          <div className="flex items-center gap-1">
                            <Wrench className="h-4 w-4" />
                            <span>{log.mechanic}</span>
                          </div>
                          <div className="flex items-center gap-1">
                            <span>@ {log.mileage} mi</span>
                          </div>
                        </div>
                      </div>

                      {/* NFT Hash */}
                      <div className="md:text-right">
                        <p className="text-xs text-muted-foreground mb-1">NFT Hash</p>
                        <div className="flex items-center gap-2 bg-secondary rounded-lg px-3 py-2">
                          <Hash className="h-4 w-4 text-primary" />
                          <code className="text-sm font-mono text-foreground">{log.nftHash}</code>
                          <Button variant="ghost" size="icon" className="h-6 w-6 text-muted-foreground hover:text-foreground">
                            <ExternalLink className="h-3 w-3" />
                          </Button>
                        </div>
                      </div>
                    </div>
                  </CardContent>
                </Card>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  )
}
