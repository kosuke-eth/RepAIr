"use client"

import { useState } from "react"
import { Button } from "@/components/ui/button"
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card"
import { Switch } from "@/components/ui/switch"
import { Input } from "@/components/ui/input"
import { Check, Glasses, Wrench, Shield, Zap, Crown, CreditCard, Lock, ChevronLeft, ChevronRight, MapPin, Truck, Package } from "lucide-react"

type CheckoutStep = "plan" | "shipping" | "payment" | "confirmation"

export default function Pricing() {
  const [includeHardware, setIncludeHardware] = useState(false)
  const [selectedPlan, setSelectedPlan] = useState<string | null>(null)
  const [checkoutStep, setCheckoutStep] = useState<CheckoutStep>("plan")
  
  // Shipping form state
  const [shippingForm, setShippingForm] = useState({
    firstName: "",
    lastName: "",
    email: "",
    phone: "",
    address: "",
    apartment: "",
    city: "",
    state: "",
    zipCode: "",
    country: "United States"
  })

  // Payment form state
  const [paymentForm, setPaymentForm] = useState({
    cardNumber: "",
    expiry: "",
    cvc: "",
    nameOnCard: "",
    sameAsShipping: true
  })

  const plans = [
    {
      id: "basic",
      name: "DIY Beginner",
      price: includeHardware ? 149 : 29,
      period: includeHardware ? "one-time" : "month",
      description: "Perfect for weekend warriors and car enthusiasts",
      icon: Wrench,
      features: [
        "AR guides for standard maintenance",
        "Basic AI troubleshooting",
        "Parts discount (5%)",
        "Community support",
        "Up to 2 vehicles",
      ],
      highlighted: false,
    },
    {
      id: "pro",
      name: "Pro Garage",
      price: includeHardware ? 399 : 79,
      period: includeHardware ? "one-time" : "month",
      description: "For serious mechanics and small shops",
      icon: Zap,
      features: [
        "Everything in DIY Beginner",
        "Advanced diagnostic data",
        "VoiceOS hands-free mode",
        "Priority parts sourcing (10% off)",
        "Up to 10 vehicles",
        "Phone & email support",
      ],
      highlighted: true,
    },
    {
      id: "master",
      name: "Master Mechanic",
      price: includeHardware ? 600 : 149,
      period: includeHardware ? "lifetime" : "month",
      description: "The ultimate toolkit for professionals",
      icon: Crown,
      features: [
        "Everything in Pro Garage",
        "Web3 NFT repair logs",
        "Trust Ledger blockchain history",
        "Unlimited vehicles",
        "repAIr AR Glasses included",
        "White-glove onboarding",
        "24/7 priority support",
      ],
      highlighted: false,
    },
  ]

  const selectedPlanData = plans.find(p => p.id === selectedPlan)

  const handleProceedToShipping = () => {
    if (selectedPlan) {
      setCheckoutStep("shipping")
    }
  }

  const handleProceedToPayment = () => {
    setCheckoutStep("payment")
  }

  const handleConfirmOrder = () => {
    setCheckoutStep("confirmation")
  }

  const renderStepIndicator = () => {
    const steps = [
      { id: "plan", label: "Plan" },
      { id: "shipping", label: "Shipping" },
      { id: "payment", label: "Payment" },
      { id: "confirmation", label: "Done" }
    ]
    const currentIndex = steps.findIndex(s => s.id === checkoutStep)

    return (
      <div className="flex items-center justify-center gap-2 mb-8">
        {steps.map((step, i) => (
          <div key={step.id} className="flex items-center">
            <div className={`flex items-center gap-2 px-3 py-1.5 rounded-full text-sm ${
              i <= currentIndex 
                ? "bg-primary text-primary-foreground" 
                : "bg-secondary text-muted-foreground"
            }`}>
              <span className="w-5 h-5 rounded-full flex items-center justify-center text-xs font-bold bg-background/20">
                {i < currentIndex ? <Check className="h-3 w-3" /> : i + 1}
              </span>
              <span className="hidden sm:inline">{step.label}</span>
            </div>
            {i < steps.length - 1 && (
              <ChevronRight className="h-4 w-4 text-muted-foreground mx-1" />
            )}
          </div>
        ))}
      </div>
    )
  }

  // Plan Selection View
  if (checkoutStep === "plan") {
    return (
      <div className="p-8 overflow-y-auto">
        <div className="max-w-5xl mx-auto">
          <div className="text-center mb-12">
            <h1 className="text-3xl font-bold text-foreground">Choose Your Plan</h1>
            <p className="text-muted-foreground mt-2">
              Scale your repair capabilities with the right subscription
            </p>

            <div className="mt-8 inline-flex items-center gap-4 bg-secondary/50 rounded-full px-6 py-3">
              <span className={`text-sm ${!includeHardware ? "text-foreground font-medium" : "text-muted-foreground"}`}>
                SaaS Only
              </span>
              <Switch
                checked={includeHardware}
                onCheckedChange={setIncludeHardware}
              />
              <span className={`text-sm ${includeHardware ? "text-foreground font-medium" : "text-muted-foreground"}`}>
                + Hardware Bundle
              </span>
            </div>
          </div>

          <div className="grid md:grid-cols-3 gap-6">
            {plans.map((plan) => (
              <Card
                key={plan.id}
                className={`bg-card border-border relative overflow-hidden transition-all cursor-pointer ${
                  plan.highlighted ? "border-primary ring-1 ring-primary" : ""
                } ${selectedPlan === plan.id ? "scale-105 shadow-xl shadow-primary/20" : "hover:border-primary/50"}`}
                onClick={() => setSelectedPlan(plan.id)}
              >
                {plan.highlighted && (
                  <div className="absolute top-0 left-0 right-0 bg-primary text-primary-foreground text-xs text-center py-1 font-medium">
                    Most Popular
                  </div>
                )}
                <CardHeader className={plan.highlighted ? "pt-8" : ""}>
                  <div className="w-12 h-12 rounded-lg bg-primary/10 flex items-center justify-center mb-4">
                    <plan.icon className="h-6 w-6 text-primary" />
                  </div>
                  <CardTitle className="text-foreground">{plan.name}</CardTitle>
                  <CardDescription className="text-muted-foreground">{plan.description}</CardDescription>
                </CardHeader>
                <CardContent>
                  <div className="mb-6">
                    <span className="text-4xl font-bold text-foreground">${plan.price}</span>
                    <span className="text-muted-foreground">/{plan.period}</span>
                  </div>
                  <ul className="space-y-3 mb-6">
                    {plan.features.map((feature, i) => (
                      <li key={i} className="flex items-start gap-3">
                        <Check className="h-5 w-5 text-primary shrink-0 mt-0.5" />
                        <span className="text-sm text-foreground">{feature}</span>
                      </li>
                    ))}
                  </ul>
                  <Button
                    className={`w-full ${
                      plan.highlighted || selectedPlan === plan.id
                        ? "bg-primary hover:bg-primary/90"
                        : "bg-secondary hover:bg-secondary/80 text-foreground"
                    }`}
                    onClick={(e) => {
                      e.stopPropagation()
                      setSelectedPlan(plan.id)
                    }}
                  >
                    {selectedPlan === plan.id ? "Selected" : "Select Plan"}
                  </Button>
                </CardContent>
              </Card>
            ))}
          </div>

          {includeHardware && (
            <Card className="mt-8 bg-gradient-to-r from-primary/10 to-accent/10 border-primary/30">
              <CardContent className="p-6">
                <div className="flex items-center gap-6">
                  <div className="w-20 h-20 rounded-xl bg-primary/20 flex items-center justify-center shrink-0">
                    <Glasses className="h-10 w-10 text-primary" />
                  </div>
                  <div>
                    <h3 className="font-bold text-lg text-foreground">repAIr AR Glasses</h3>
                    <p className="text-muted-foreground mt-1">
                      Lightweight AR glasses with on-device Cactus Compute vision processing, 
                      VoiceOS integration, and all-day battery life. Ships within 5 business days.
                    </p>
                  </div>
                </div>
              </CardContent>
            </Card>
          )}

          {selectedPlan && (
            <div className="mt-8 flex justify-center">
              <Button 
                size="lg" 
                className="bg-primary hover:bg-primary/90 px-12"
                onClick={handleProceedToShipping}
              >
                Continue to Checkout
                <ChevronRight className="h-4 w-4 ml-2" />
              </Button>
            </div>
          )}
        </div>
      </div>
    )
  }

  // Shipping Address View
  if (checkoutStep === "shipping") {
    return (
      <div className="p-8 overflow-y-auto">
        <div className="max-w-3xl mx-auto">
          {renderStepIndicator()}
          
          <Card className="bg-card border-border">
            <CardHeader>
              <CardTitle className="text-foreground flex items-center gap-2">
                <MapPin className="h-5 w-5 text-primary" />
                Shipping Address
              </CardTitle>
              <CardDescription>Where should we deliver your order?</CardDescription>
            </CardHeader>
            <CardContent className="space-y-6">
              <div className="grid md:grid-cols-2 gap-4">
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">First Name</label>
                  <Input
                    placeholder="John"
                    value={shippingForm.firstName}
                    onChange={(e) => setShippingForm({...shippingForm, firstName: e.target.value})}
                    className="bg-input border-border"
                  />
                </div>
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">Last Name</label>
                  <Input
                    placeholder="Doe"
                    value={shippingForm.lastName}
                    onChange={(e) => setShippingForm({...shippingForm, lastName: e.target.value})}
                    className="bg-input border-border"
                  />
                </div>
              </div>

              <div className="grid md:grid-cols-2 gap-4">
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">Email</label>
                  <Input
                    type="email"
                    placeholder="john@example.com"
                    value={shippingForm.email}
                    onChange={(e) => setShippingForm({...shippingForm, email: e.target.value})}
                    className="bg-input border-border"
                  />
                </div>
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">Phone Number</label>
                  <Input
                    type="tel"
                    placeholder="+1 (555) 000-0000"
                    value={shippingForm.phone}
                    onChange={(e) => setShippingForm({...shippingForm, phone: e.target.value})}
                    className="bg-input border-border"
                  />
                </div>
              </div>

              <div className="space-y-2">
                <label className="text-sm text-muted-foreground">Street Address</label>
                <Input
                  placeholder="123 Main Street"
                  value={shippingForm.address}
                  onChange={(e) => setShippingForm({...shippingForm, address: e.target.value})}
                  className="bg-input border-border"
                />
              </div>

              <div className="space-y-2">
                <label className="text-sm text-muted-foreground">Apartment, suite, etc. (optional)</label>
                <Input
                  placeholder="Apt 4B"
                  value={shippingForm.apartment}
                  onChange={(e) => setShippingForm({...shippingForm, apartment: e.target.value})}
                  className="bg-input border-border"
                />
              </div>

              <div className="grid md:grid-cols-3 gap-4">
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">City</label>
                  <Input
                    placeholder="San Francisco"
                    value={shippingForm.city}
                    onChange={(e) => setShippingForm({...shippingForm, city: e.target.value})}
                    className="bg-input border-border"
                  />
                </div>
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">State</label>
                  <Input
                    placeholder="CA"
                    value={shippingForm.state}
                    onChange={(e) => setShippingForm({...shippingForm, state: e.target.value})}
                    className="bg-input border-border"
                  />
                </div>
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">ZIP Code</label>
                  <Input
                    placeholder="94105"
                    value={shippingForm.zipCode}
                    onChange={(e) => setShippingForm({...shippingForm, zipCode: e.target.value})}
                    className="bg-input border-border"
                  />
                </div>
              </div>

              <div className="space-y-2">
                <label className="text-sm text-muted-foreground">Country</label>
                <Input
                  value={shippingForm.country}
                  onChange={(e) => setShippingForm({...shippingForm, country: e.target.value})}
                  className="bg-input border-border"
                />
              </div>

              {/* Shipping Options */}
              {includeHardware && (
                <div className="border-t border-border pt-6">
                  <h4 className="font-semibold text-foreground mb-4 flex items-center gap-2">
                    <Truck className="h-4 w-4" />
                    Shipping Method
                  </h4>
                  <div className="space-y-3">
                    <label className="flex items-center gap-4 p-4 rounded-lg border border-primary bg-primary/5 cursor-pointer">
                      <input type="radio" name="shipping" defaultChecked className="accent-primary" />
                      <div className="flex-1">
                        <p className="font-medium text-foreground">Standard Shipping</p>
                        <p className="text-sm text-muted-foreground">5-7 business days</p>
                      </div>
                      <span className="text-foreground font-medium">Free</span>
                    </label>
                    <label className="flex items-center gap-4 p-4 rounded-lg border border-border hover:border-primary/50 cursor-pointer">
                      <input type="radio" name="shipping" className="accent-primary" />
                      <div className="flex-1">
                        <p className="font-medium text-foreground">Express Shipping</p>
                        <p className="text-sm text-muted-foreground">2-3 business days</p>
                      </div>
                      <span className="text-foreground font-medium">$24.99</span>
                    </label>
                    <label className="flex items-center gap-4 p-4 rounded-lg border border-border hover:border-primary/50 cursor-pointer">
                      <input type="radio" name="shipping" className="accent-primary" />
                      <div className="flex-1">
                        <p className="font-medium text-foreground">Next Day Delivery</p>
                        <p className="text-sm text-muted-foreground">Order by 2pm for delivery tomorrow</p>
                      </div>
                      <span className="text-foreground font-medium">$49.99</span>
                    </label>
                  </div>
                </div>
              )}
            </CardContent>
          </Card>

          <div className="flex gap-4 mt-6">
            <Button 
              variant="outline" 
              className="border-border"
              onClick={() => setCheckoutStep("plan")}
            >
              <ChevronLeft className="h-4 w-4 mr-2" />
              Back
            </Button>
            <Button 
              className="flex-1 bg-primary hover:bg-primary/90"
              onClick={handleProceedToPayment}
            >
              Continue to Payment
              <ChevronRight className="h-4 w-4 ml-2" />
            </Button>
          </div>
        </div>
      </div>
    )
  }

  // Payment View
  if (checkoutStep === "payment") {
    return (
      <div className="p-8 overflow-y-auto">
        <div className="max-w-4xl mx-auto">
          {renderStepIndicator()}

          <div className="grid md:grid-cols-5 gap-8">
            <div className="md:col-span-3">
              <Card className="bg-card border-border">
                <CardHeader>
                  <CardTitle className="text-foreground flex items-center gap-2">
                    <CreditCard className="h-5 w-5 text-primary" />
                    Payment Information
                  </CardTitle>
                </CardHeader>
                <CardContent className="space-y-6">
                  <div className="space-y-2">
                    <label className="text-sm text-muted-foreground">Name on Card</label>
                    <Input
                      placeholder="John Doe"
                      value={paymentForm.nameOnCard}
                      onChange={(e) => setPaymentForm({...paymentForm, nameOnCard: e.target.value})}
                      className="bg-input border-border"
                    />
                  </div>

                  <div className="space-y-2">
                    <label className="text-sm text-muted-foreground">Card Number</label>
                    <div className="relative">
                      <Input
                        placeholder="4242 4242 4242 4242"
                        value={paymentForm.cardNumber}
                        onChange={(e) => setPaymentForm({...paymentForm, cardNumber: e.target.value})}
                        className="bg-input border-border pr-12"
                      />
                      <Lock className="absolute right-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
                    </div>
                  </div>

                  <div className="grid grid-cols-2 gap-4">
                    <div className="space-y-2">
                      <label className="text-sm text-muted-foreground">Expiry Date</label>
                      <Input
                        placeholder="MM/YY"
                        value={paymentForm.expiry}
                        onChange={(e) => setPaymentForm({...paymentForm, expiry: e.target.value})}
                        className="bg-input border-border"
                      />
                    </div>
                    <div className="space-y-2">
                      <label className="text-sm text-muted-foreground">CVC</label>
                      <Input
                        placeholder="123"
                        value={paymentForm.cvc}
                        onChange={(e) => setPaymentForm({...paymentForm, cvc: e.target.value})}
                        className="bg-input border-border"
                      />
                    </div>
                  </div>

                  <label className="flex items-center gap-3 pt-2">
                    <input 
                      type="checkbox" 
                      checked={paymentForm.sameAsShipping}
                      onChange={(e) => setPaymentForm({...paymentForm, sameAsShipping: e.target.checked})}
                      className="accent-primary w-4 h-4" 
                    />
                    <span className="text-sm text-foreground">Billing address same as shipping</span>
                  </label>

                  <div className="border-t border-border pt-4 flex items-center gap-2 text-sm text-muted-foreground">
                    <Shield className="h-4 w-4" />
                    <span>Your payment is secured with 256-bit SSL encryption</span>
                  </div>
                </CardContent>
              </Card>

              <div className="flex gap-4 mt-6">
                <Button 
                  variant="outline" 
                  className="border-border"
                  onClick={() => setCheckoutStep("shipping")}
                >
                  <ChevronLeft className="h-4 w-4 mr-2" />
                  Back
                </Button>
                <Button 
                  className="flex-1 bg-primary hover:bg-primary/90"
                  onClick={handleConfirmOrder}
                >
                  <Lock className="h-4 w-4 mr-2" />
                  Complete Purchase
                </Button>
              </div>
            </div>

            {/* Order Summary Sidebar */}
            <div className="md:col-span-2">
              <Card className="bg-secondary/30 border-border sticky top-8">
                <CardHeader>
                  <CardTitle className="text-lg text-foreground">Order Summary</CardTitle>
                </CardHeader>
                <CardContent className="space-y-4">
                  {selectedPlanData && (
                    <div className="flex items-start gap-4 pb-4 border-b border-border">
                      <div className="w-12 h-12 rounded-lg bg-primary/10 flex items-center justify-center">
                        <selectedPlanData.icon className="h-6 w-6 text-primary" />
                      </div>
                      <div className="flex-1">
                        <p className="font-medium text-foreground">{selectedPlanData.name}</p>
                        <p className="text-sm text-muted-foreground">
                          {includeHardware ? "Hardware Bundle" : "Software Subscription"}
                        </p>
                      </div>
                      <p className="font-medium text-foreground">${selectedPlanData.price}</p>
                    </div>
                  )}

                  {includeHardware && (
                    <div className="flex items-start gap-4 pb-4 border-b border-border">
                      <div className="w-12 h-12 rounded-lg bg-accent/10 flex items-center justify-center">
                        <Glasses className="h-6 w-6 text-accent" />
                      </div>
                      <div className="flex-1">
                        <p className="font-medium text-foreground">repAIr AR Glasses</p>
                        <p className="text-sm text-muted-foreground">Included in bundle</p>
                      </div>
                      <p className="font-medium text-green-500">Included</p>
                    </div>
                  )}

                  <div className="space-y-2 text-sm">
                    <div className="flex justify-between">
                      <span className="text-muted-foreground">Subtotal</span>
                      <span className="text-foreground">${selectedPlanData?.price}</span>
                    </div>
                    <div className="flex justify-between">
                      <span className="text-muted-foreground">Shipping</span>
                      <span className="text-foreground">{includeHardware ? "Free" : "N/A"}</span>
                    </div>
                    <div className="flex justify-between">
                      <span className="text-muted-foreground">Tax</span>
                      <span className="text-foreground">Calculated at checkout</span>
                    </div>
                  </div>

                  <div className="border-t border-border pt-4 flex justify-between">
                    <span className="font-semibold text-foreground">Total</span>
                    <div className="text-right">
                      <span className="font-bold text-primary text-xl">${selectedPlanData?.price}</span>
                      <p className="text-xs text-muted-foreground">/{selectedPlanData?.period}</p>
                    </div>
                  </div>

                  <div className="bg-primary/10 rounded-lg p-3 text-sm">
                    <p className="text-foreground font-medium">Shipping to:</p>
                    <p className="text-muted-foreground mt-1">
                      {shippingForm.firstName} {shippingForm.lastName}<br />
                      {shippingForm.address}<br />
                      {shippingForm.city}, {shippingForm.state} {shippingForm.zipCode}
                    </p>
                  </div>
                </CardContent>
              </Card>
            </div>
          </div>
        </div>
      </div>
    )
  }

  // Confirmation View
  if (checkoutStep === "confirmation") {
    return (
      <div className="p-8 flex items-center justify-center min-h-screen">
        <div className="max-w-lg w-full text-center">
          <div className="w-24 h-24 mx-auto rounded-full bg-green-500/20 flex items-center justify-center mb-8">
            <Check className="h-12 w-12 text-green-500" />
          </div>
          
          <h1 className="text-3xl font-bold text-foreground mb-4">Order Confirmed!</h1>
          <p className="text-muted-foreground mb-8">
            Thank you for your purchase. We've sent a confirmation email to {shippingForm.email}
          </p>

          <Card className="bg-card border-border text-left mb-8">
            <CardContent className="p-6 space-y-4">
              <div className="flex items-center gap-4">
                <Package className="h-8 w-8 text-primary" />
                <div>
                  <p className="font-semibold text-foreground">Order #SF-{Date.now().toString().slice(-8)}</p>
                  <p className="text-sm text-muted-foreground">
                    {selectedPlanData?.name} - ${selectedPlanData?.price}/{selectedPlanData?.period}
                  </p>
                </div>
              </div>
              
              {includeHardware && (
                <div className="flex items-center gap-4 pt-4 border-t border-border">
                  <Truck className="h-8 w-8 text-accent" />
                  <div>
                    <p className="font-semibold text-foreground">Estimated Delivery</p>
                    <p className="text-sm text-muted-foreground">5-7 business days</p>
                  </div>
                </div>
              )}
            </CardContent>
          </Card>

          <div className="flex gap-4">
            <Button 
              variant="outline" 
              className="flex-1 border-border"
              onClick={() => {
                setCheckoutStep("plan")
                setSelectedPlan(null)
              }}
            >
              Back to Plans
            </Button>
            <Button className="flex-1 bg-primary hover:bg-primary/90">
              Go to Dashboard
            </Button>
          </div>
        </div>
      </div>
    )
  }

  return null
}
