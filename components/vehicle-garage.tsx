"use client"

import { useState } from "react"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Tabs, TabsContent, TabsList, TabsTrigger } from "@/components/ui/tabs"
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select"
import { Car, Bike, Plus, Scan, MoreVertical, Wrench, Calendar, Gauge } from "lucide-react"

interface Vehicle {
  id: string
  type: "car" | "motorcycle"
  make: string
  model: string
  year: string
  engine: string
  vin: string
  mileage: string
  lastService: string
}

const initialVehicles: Vehicle[] = [
  {
    id: "1",
    type: "car",
    make: "Ford",
    model: "F-150",
    year: "2018",
    engine: "3.5L V6 EcoBoost",
    vin: "1FTEW1EP5JFB12345",
    mileage: "45,230",
    lastService: "Feb 2026"
  },
  {
    id: "2",
    type: "car",
    make: "Toyota",
    model: "Camry",
    year: "2021",
    engine: "2.5L I4",
    vin: "4T1B11HK3MU123456",
    mileage: "22,100",
    lastService: "Jan 2026"
  },
  {
    id: "3",
    type: "motorcycle",
    make: "Harley-Davidson",
    model: "Iron 883",
    year: "2020",
    engine: "883cc V-Twin",
    vin: "1HD4LE210LC123456",
    mileage: "8,500",
    lastService: "Dec 2025"
  }
]

export default function VehicleGarage() {
  const [vehicles, setVehicles] = useState<Vehicle[]>(initialVehicles)
  const [selectedVehicle, setSelectedVehicle] = useState<Vehicle>(vehicles[0])
  const [showAddForm, setShowAddForm] = useState(false)
  const [newVehicle, setNewVehicle] = useState<Partial<Vehicle>>({
    type: "car",
    make: "",
    model: "",
    year: "",
    engine: "",
    vin: "",
    mileage: "",
    lastService: "Never"
  })

  const handleAddVehicle = () => {
    if (newVehicle.make && newVehicle.model && newVehicle.year) {
      const vehicle: Vehicle = {
        id: Date.now().toString(),
        type: newVehicle.type || "car",
        make: newVehicle.make,
        model: newVehicle.model,
        year: newVehicle.year,
        engine: newVehicle.engine || "Unknown",
        vin: newVehicle.vin || "Not provided",
        mileage: newVehicle.mileage || "0",
        lastService: "Never"
      }
      setVehicles([...vehicles, vehicle])
      setShowAddForm(false)
      setNewVehicle({
        type: "car",
        make: "",
        model: "",
        year: "",
        engine: "",
        vin: "",
        mileage: "",
        lastService: "Never"
      })
    }
  }

  return (
    <div className="p-8">
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-foreground">Vehicle Garage</h1>
        <p className="text-muted-foreground mt-1">Manage your vehicles and maintenance history</p>
      </div>

      {/* Selected Vehicle Card */}
      <Card className="bg-card border-border mb-8">
        <CardHeader className="flex flex-row items-center justify-between">
          <div>
            <p className="text-sm text-muted-foreground">Currently Selected</p>
            <CardTitle className="text-2xl text-foreground">
              {selectedVehicle.year} {selectedVehicle.make} {selectedVehicle.model}
            </CardTitle>
          </div>
          <div className="w-16 h-16 rounded-xl bg-primary/10 flex items-center justify-center">
            {selectedVehicle.type === "car" ? (
              <Car className="h-8 w-8 text-primary" />
            ) : (
              <Bike className="h-8 w-8 text-primary" />
            )}
          </div>
        </CardHeader>
        <CardContent>
          <div className="grid grid-cols-2 md:grid-cols-4 gap-6">
            <div className="flex items-center gap-3">
              <div className="w-10 h-10 rounded-lg bg-secondary flex items-center justify-center">
                <Wrench className="h-5 w-5 text-muted-foreground" />
              </div>
              <div>
                <p className="text-xs text-muted-foreground">Engine</p>
                <p className="text-sm font-medium text-foreground">{selectedVehicle.engine}</p>
              </div>
            </div>
            <div className="flex items-center gap-3">
              <div className="w-10 h-10 rounded-lg bg-secondary flex items-center justify-center">
                <Gauge className="h-5 w-5 text-muted-foreground" />
              </div>
              <div>
                <p className="text-xs text-muted-foreground">Mileage</p>
                <p className="text-sm font-medium text-foreground">{selectedVehicle.mileage} mi</p>
              </div>
            </div>
            <div className="flex items-center gap-3">
              <div className="w-10 h-10 rounded-lg bg-secondary flex items-center justify-center">
                <Calendar className="h-5 w-5 text-muted-foreground" />
              </div>
              <div>
                <p className="text-xs text-muted-foreground">Last Service</p>
                <p className="text-sm font-medium text-foreground">{selectedVehicle.lastService}</p>
              </div>
            </div>
            <div className="flex items-center gap-3">
              <div className="w-10 h-10 rounded-lg bg-secondary flex items-center justify-center">
                <Scan className="h-5 w-5 text-muted-foreground" />
              </div>
              <div>
                <p className="text-xs text-muted-foreground">VIN</p>
                <p className="text-sm font-medium text-foreground font-mono">{selectedVehicle.vin.slice(0, 11)}...</p>
              </div>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Vehicle Tabs */}
      <Tabs defaultValue="cars" className="space-y-6">
        <div className="flex items-center justify-between">
          <TabsList className="bg-muted">
            <TabsTrigger value="cars" className="gap-2">
              <Car className="h-4 w-4" />
              Cars
            </TabsTrigger>
            <TabsTrigger value="motorcycles" className="gap-2">
              <Bike className="h-4 w-4" />
              Motorcycles
            </TabsTrigger>
          </TabsList>
          <Button onClick={() => setShowAddForm(true)} className="bg-primary">
            <Plus className="h-4 w-4 mr-2" />
            Add Vehicle
          </Button>
        </div>

        <TabsContent value="cars" className="space-y-4">
          <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-4">
            {vehicles.filter(v => v.type === "car").map((vehicle) => (
              <Card
                key={vehicle.id}
                className={`bg-card border-border cursor-pointer transition-all hover:border-primary ${
                  selectedVehicle.id === vehicle.id ? "border-primary ring-1 ring-primary" : ""
                }`}
                onClick={() => setSelectedVehicle(vehicle)}
              >
                <CardContent className="p-4">
                  <div className="flex items-start justify-between">
                    <div className="flex items-center gap-3">
                      <div className="w-12 h-12 rounded-lg bg-secondary flex items-center justify-center">
                        <Car className="h-6 w-6 text-primary" />
                      </div>
                      <div>
                        <p className="font-semibold text-foreground">{vehicle.year} {vehicle.make}</p>
                        <p className="text-sm text-muted-foreground">{vehicle.model}</p>
                      </div>
                    </div>
                    <Button variant="ghost" size="icon" className="text-muted-foreground">
                      <MoreVertical className="h-4 w-4" />
                    </Button>
                  </div>
                  <div className="mt-4 pt-4 border-t border-border flex justify-between text-sm">
                    <span className="text-muted-foreground">{vehicle.mileage} mi</span>
                    <span className="text-muted-foreground">{vehicle.lastService}</span>
                  </div>
                </CardContent>
              </Card>
            ))}
          </div>
        </TabsContent>

        <TabsContent value="motorcycles" className="space-y-4">
          <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-4">
            {vehicles.filter(v => v.type === "motorcycle").map((vehicle) => (
              <Card
                key={vehicle.id}
                className={`bg-card border-border cursor-pointer transition-all hover:border-primary ${
                  selectedVehicle.id === vehicle.id ? "border-primary ring-1 ring-primary" : ""
                }`}
                onClick={() => setSelectedVehicle(vehicle)}
              >
                <CardContent className="p-4">
                  <div className="flex items-start justify-between">
                    <div className="flex items-center gap-3">
                      <div className="w-12 h-12 rounded-lg bg-secondary flex items-center justify-center">
                        <Bike className="h-6 w-6 text-accent" />
                      </div>
                      <div>
                        <p className="font-semibold text-foreground">{vehicle.year} {vehicle.make}</p>
                        <p className="text-sm text-muted-foreground">{vehicle.model}</p>
                      </div>
                    </div>
                    <Button variant="ghost" size="icon" className="text-muted-foreground">
                      <MoreVertical className="h-4 w-4" />
                    </Button>
                  </div>
                  <div className="mt-4 pt-4 border-t border-border flex justify-between text-sm">
                    <span className="text-muted-foreground">{vehicle.mileage} mi</span>
                    <span className="text-muted-foreground">{vehicle.lastService}</span>
                  </div>
                </CardContent>
              </Card>
            ))}
          </div>
        </TabsContent>
      </Tabs>

      {/* Add Vehicle Form Modal */}
      {showAddForm && (
        <div className="fixed inset-0 bg-background/80 backdrop-blur-sm flex items-center justify-center z-50">
          <Card className="w-full max-w-lg bg-card border-border">
            <CardHeader>
              <CardTitle className="text-foreground">Add New Vehicle</CardTitle>
            </CardHeader>
            <CardContent className="space-y-4">
              <div className="grid grid-cols-2 gap-4">
                <Button
                  variant={newVehicle.type === "car" ? "default" : "outline"}
                  onClick={() => setNewVehicle({ ...newVehicle, type: "car" })}
                  className={newVehicle.type === "car" ? "bg-primary" : "border-border"}
                >
                  <Car className="h-4 w-4 mr-2" />
                  Car
                </Button>
                <Button
                  variant={newVehicle.type === "motorcycle" ? "default" : "outline"}
                  onClick={() => setNewVehicle({ ...newVehicle, type: "motorcycle" })}
                  className={newVehicle.type === "motorcycle" ? "bg-primary" : "border-border"}
                >
                  <Bike className="h-4 w-4 mr-2" />
                  Motorcycle
                </Button>
              </div>
              
              <div className="space-y-2">
                <label className="text-sm text-muted-foreground">VIN</label>
                <div className="flex gap-2">
                  <Input
                    placeholder="Enter VIN or scan"
                    value={newVehicle.vin}
                    onChange={(e) => setNewVehicle({ ...newVehicle, vin: e.target.value })}
                    className="bg-input border-border"
                  />
                  <Button variant="outline" className="border-border shrink-0">
                    <Scan className="h-4 w-4 mr-2" />
                    Scan via Glasses
                  </Button>
                </div>
              </div>

              <div className="grid grid-cols-2 gap-4">
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">Make</label>
                  <Select onValueChange={(v) => setNewVehicle({ ...newVehicle, make: v })}>
                    <SelectTrigger className="bg-input border-border">
                      <SelectValue placeholder="Select make" />
                    </SelectTrigger>
                    <SelectContent>
                      <SelectItem value="Ford">Ford</SelectItem>
                      <SelectItem value="Toyota">Toyota</SelectItem>
                      <SelectItem value="Honda">Honda</SelectItem>
                      <SelectItem value="Chevrolet">Chevrolet</SelectItem>
                      <SelectItem value="BMW">BMW</SelectItem>
                      <SelectItem value="Harley-Davidson">Harley-Davidson</SelectItem>
                    </SelectContent>
                  </Select>
                </div>
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">Model</label>
                  <Input
                    placeholder="Model"
                    value={newVehicle.model}
                    onChange={(e) => setNewVehicle({ ...newVehicle, model: e.target.value })}
                    className="bg-input border-border"
                  />
                </div>
              </div>

              <div className="grid grid-cols-2 gap-4">
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">Year</label>
                  <Select onValueChange={(v) => setNewVehicle({ ...newVehicle, year: v })}>
                    <SelectTrigger className="bg-input border-border">
                      <SelectValue placeholder="Select year" />
                    </SelectTrigger>
                    <SelectContent>
                      {Array.from({ length: 30 }, (_, i) => 2026 - i).map((year) => (
                        <SelectItem key={year} value={year.toString()}>
                          {year}
                        </SelectItem>
                      ))}
                    </SelectContent>
                  </Select>
                </div>
                <div className="space-y-2">
                  <label className="text-sm text-muted-foreground">Engine</label>
                  <Input
                    placeholder="e.g., 3.5L V6"
                    value={newVehicle.engine}
                    onChange={(e) => setNewVehicle({ ...newVehicle, engine: e.target.value })}
                    className="bg-input border-border"
                  />
                </div>
              </div>

              <div className="space-y-2">
                <label className="text-sm text-muted-foreground">Current Mileage</label>
                <Input
                  placeholder="e.g., 45000"
                  value={newVehicle.mileage}
                  onChange={(e) => setNewVehicle({ ...newVehicle, mileage: e.target.value })}
                  className="bg-input border-border"
                />
              </div>

              <div className="flex gap-4 pt-4">
                <Button variant="outline" className="flex-1 border-border" onClick={() => setShowAddForm(false)}>
                  Cancel
                </Button>
                <Button className="flex-1 bg-primary" onClick={handleAddVehicle}>
                  Add Vehicle
                </Button>
              </div>
            </CardContent>
          </Card>
        </div>
      )}
    </div>
  )
}
