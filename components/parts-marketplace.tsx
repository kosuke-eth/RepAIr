"use client"

import { useState } from "react"
import { Button } from "@/components/ui/button"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Input } from "@/components/ui/input"
import { Badge } from "@/components/ui/badge"
import { Search, Filter, Truck, Star, Check, ShoppingCart, Zap, Clock, Shield } from "lucide-react"

interface Part {
  id: string
  name: string
  type: "oem" | "aftermarket"
  brand: string
  price: number
  originalPrice?: number
  rating: number
  reviews: number
  delivery: string
  inStock: boolean
  recommended?: boolean
  supplier: string
  warranty: string
}

const parts: Part[] = [
  {
    id: "1",
    name: "Front Brake Pads Set",
    type: "oem",
    brand: "Motorcraft (OEM)",
    price: 89.99,
    originalPrice: 119.99,
    rating: 4.9,
    reviews: 1247,
    delivery: "Tomorrow by 5pm",
    inStock: true,
    recommended: true,
    supplier: "AutoZone",
    warranty: "2 Year"
  },
  {
    id: "2",
    name: "Front Brake Pads Set",
    type: "aftermarket",
    brand: "Bosch QuietCast",
    price: 54.99,
    rating: 4.7,
    reviews: 3892,
    delivery: "Tomorrow by 5pm",
    inStock: true,
    supplier: "O'Reilly Auto Parts",
    warranty: "1 Year"
  },
  {
    id: "3",
    name: "Front Brake Pads Set",
    type: "aftermarket",
    brand: "ACDelco Advantage",
    price: 42.99,
    rating: 4.5,
    reviews: 2156,
    delivery: "2-3 Business Days",
    inStock: true,
    supplier: "Amazon",
    warranty: "1 Year"
  },
  {
    id: "4",
    name: "Brake Rotor (Front)",
    type: "oem",
    brand: "Motorcraft",
    price: 129.99,
    originalPrice: 159.99,
    rating: 4.8,
    reviews: 856,
    delivery: "Tomorrow by 5pm",
    inStock: true,
    supplier: "AutoZone",
    warranty: "2 Year"
  },
  {
    id: "5",
    name: "Brake Rotor (Front)",
    type: "aftermarket",
    brand: "DuraGo",
    price: 79.99,
    rating: 4.6,
    reviews: 1523,
    delivery: "Tomorrow by 5pm",
    inStock: true,
    supplier: "Advance Auto Parts",
    warranty: "1 Year"
  },
]

export default function PartsMarketplace() {
  const [searchQuery, setSearchQuery] = useState("")
  const [filter, setFilter] = useState<"all" | "oem" | "aftermarket">("all")
  const [cart, setCart] = useState<string[]>([])

  const filteredParts = parts.filter(part => {
    const matchesSearch = part.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
                         part.brand.toLowerCase().includes(searchQuery.toLowerCase())
    const matchesFilter = filter === "all" || part.type === filter
    return matchesSearch && matchesFilter
  })

  const addToCart = (partId: string) => {
    if (!cart.includes(partId)) {
      setCart([...cart, partId])
    }
  }

  const cartTotal = cart.reduce((total, id) => {
    const part = parts.find(p => p.id === id)
    return total + (part?.price || 0)
  }, 0)

  return (
    <div className="p-8">
      <div className="max-w-6xl mx-auto">
        {/* Header */}
        <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 mb-8">
          <div>
            <h1 className="text-3xl font-bold text-foreground">Parts Marketplace</h1>
            <p className="text-muted-foreground mt-1 flex items-center gap-2">
              <Zap className="h-4 w-4 text-primary" />
              Powered by Blaxel Agent & CrustData
            </p>
          </div>
          
          {/* Cart Summary */}
          {cart.length > 0 && (
            <Card className="bg-primary/10 border-primary/30">
              <CardContent className="p-4 flex items-center gap-4">
                <ShoppingCart className="h-5 w-5 text-primary" />
                <div>
                  <p className="text-sm text-muted-foreground">{cart.length} items in cart</p>
                  <p className="font-bold text-foreground">${cartTotal.toFixed(2)}</p>
                </div>
                <Button className="bg-primary hover:bg-primary/90">
                  Checkout
                </Button>
              </CardContent>
            </Card>
          )}
        </div>

        {/* AI Recommendation Banner */}
        <Card className="bg-gradient-to-r from-accent/10 to-primary/10 border-accent/30 mb-8">
          <CardContent className="p-6">
            <div className="flex items-start gap-4">
              <div className="w-12 h-12 rounded-xl bg-accent/20 flex items-center justify-center shrink-0">
                <Zap className="h-6 w-6 text-accent" />
              </div>
              <div>
                <h3 className="font-bold text-foreground">AI Diagnosis Complete</h3>
                <p className="text-muted-foreground mt-1">
                  Based on your 2018 Ford F-150 brake inspection, your front brake pads need replacement. 
                  Current thickness: 4mm (minimum recommended: 3mm). I've sourced the best options below.
                </p>
              </div>
            </div>
          </CardContent>
        </Card>

        {/* Search and Filters */}
        <div className="flex flex-col md:flex-row gap-4 mb-6">
          <div className="relative flex-1">
            <Search className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
            <Input
              placeholder="Search parts..."
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              className="pl-10 bg-input border-border"
            />
          </div>
          <div className="flex gap-2">
            <Button
              variant={filter === "all" ? "default" : "outline"}
              onClick={() => setFilter("all")}
              className={filter === "all" ? "bg-primary" : "border-border"}
            >
              All
            </Button>
            <Button
              variant={filter === "oem" ? "default" : "outline"}
              onClick={() => setFilter("oem")}
              className={filter === "oem" ? "bg-primary" : "border-border"}
            >
              OEM Only
            </Button>
            <Button
              variant={filter === "aftermarket" ? "default" : "outline"}
              onClick={() => setFilter("aftermarket")}
              className={filter === "aftermarket" ? "bg-primary" : "border-border"}
            >
              Aftermarket
            </Button>
          </div>
        </div>

        {/* Parts Grid */}
        <div className="space-y-4">
          {filteredParts.map((part) => (
            <Card 
              key={part.id} 
              className={`bg-card border-border overflow-hidden ${
                part.recommended ? "ring-1 ring-accent" : ""
              }`}
            >
              <CardContent className="p-0">
                <div className="flex flex-col md:flex-row">
                  {/* Part Image Placeholder */}
                  <div className="w-full md:w-48 h-48 md:h-auto bg-secondary flex items-center justify-center shrink-0">
                    <div className="text-4xl">🔧</div>
                  </div>
                  
                  {/* Part Details */}
                  <div className="flex-1 p-6">
                    <div className="flex items-start justify-between gap-4">
                      <div>
                        <div className="flex items-center gap-2 mb-2">
                          {part.recommended && (
                            <Badge className="bg-accent text-accent-foreground">
                              AI Recommended
                            </Badge>
                          )}
                          <Badge variant="outline" className={
                            part.type === "oem" 
                              ? "border-primary text-primary" 
                              : "border-muted-foreground text-muted-foreground"
                          }>
                            {part.type === "oem" ? "OEM" : "Aftermarket"}
                          </Badge>
                        </div>
                        <h3 className="text-xl font-bold text-foreground">{part.name}</h3>
                        <p className="text-muted-foreground">{part.brand}</p>
                      </div>
                      <div className="text-right">
                        <div className="flex items-baseline gap-2">
                          <span className="text-2xl font-bold text-foreground">${part.price}</span>
                          {part.originalPrice && (
                            <span className="text-sm text-muted-foreground line-through">
                              ${part.originalPrice}
                            </span>
                          )}
                        </div>
                        <div className="flex items-center gap-1 mt-1">
                          <Star className="h-4 w-4 fill-accent text-accent" />
                          <span className="text-sm text-foreground">{part.rating}</span>
                          <span className="text-sm text-muted-foreground">({part.reviews.toLocaleString()})</span>
                        </div>
                      </div>
                    </div>

                    <div className="flex flex-wrap items-center gap-4 mt-4 text-sm">
                      <div className="flex items-center gap-2 text-green-500">
                        <Truck className="h-4 w-4" />
                        <span>{part.delivery}</span>
                      </div>
                      <div className="flex items-center gap-2 text-muted-foreground">
                        <Clock className="h-4 w-4" />
                        <span>{part.supplier}</span>
                      </div>
                      <div className="flex items-center gap-2 text-muted-foreground">
                        <Shield className="h-4 w-4" />
                        <span>{part.warranty} Warranty</span>
                      </div>
                    </div>

                    <div className="flex gap-3 mt-6">
                      <Button 
                        className={`${
                          cart.includes(part.id) 
                            ? "bg-green-600 hover:bg-green-700" 
                            : "bg-primary hover:bg-primary/90"
                        }`}
                        onClick={() => addToCart(part.id)}
                        disabled={cart.includes(part.id)}
                      >
                        {cart.includes(part.id) ? (
                          <>
                            <Check className="h-4 w-4 mr-2" />
                            Added to Cart
                          </>
                        ) : (
                          <>
                            <ShoppingCart className="h-4 w-4 mr-2" />
                            Add to Cart
                          </>
                        )}
                      </Button>
                      <Button variant="outline" className="border-border">
                        View Details
                      </Button>
                    </div>
                  </div>
                </div>
              </CardContent>
            </Card>
          ))}
        </div>
      </div>
    </div>
  )
}
