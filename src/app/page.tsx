"use client";

import React, { useState } from "react";
import { motion, AnimatePresence } from "framer-motion";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Sparkles, Zap, Shield, Rocket, ArrowRight, CheckCircle2 } from "lucide-react";

// Mock Data Structure
const features = [
  {
    id: "f1",
    title: "Quantum Analytics",
    description: "Deep dive into user behavior with zero-latency data processing powered by our novel edge network.",
    icon: <Zap className="w-6 h-6 text-blue-400" />,
    details: ["Real-time event streaming", "AI-driven predictive modeling", "Sub-millisecond query execution"],
    metrics: { uptime: "99.999%", speed: "0.2ms", users: "1M+" }
  },
  {
    id: "f2",
    title: "Fort Knox Security",
    description: "Military-grade encryption securing your assets. Sleep easy knowing your data is impenetrable.",
    icon: <Shield className="w-6 h-6 text-purple-400" />,
    details: ["Quantum-resistant cryptography", "Zero-knowledge architecture", "Automated threat neutralization"],
    metrics: { encryption: "AES-256-GCM", audits: "Daily", breaches: "0" }
  },
  {
    id: "f3",
    title: "Hyper-Scale Infrastructure",
    description: "Scale seamlessly from 1 to 1 billion users without writing a single line of infrastructure code.",
    icon: <Rocket className="w-6 h-6 text-pink-400" />,
    details: ["Auto-sharding databases", "Global CDN distribution", "Serverless compute on the edge"],
    metrics: { scale: "Infinite", deployments: "Instant", regions: "35+" }
  }
];

export default function Home() {
  const [activeFeature, setActiveFeature] = useState(features[0]);

  return (
    <div className="min-h-screen bg-slate-950 text-slate-50 font-sans selection:bg-indigo-500/30 overflow-hidden">
      {/* Dynamic Background Elements */}
      <div className="fixed inset-0 z-0 overflow-hidden pointer-events-none">
        <div className="absolute top-[-10%] left-[-10%] w-[40%] h-[40%] bg-indigo-600/20 rounded-full blur-[120px] mix-blend-screen" />
        <div className="absolute bottom-[-10%] right-[-10%] w-[50%] h-[50%] bg-purple-600/20 rounded-full blur-[150px] mix-blend-screen" />
      </div>

      {/* Navigation (Mock) */}
      <nav className="relative z-50 flex items-center justify-between p-6 mx-auto max-w-7xl">
        <div className="flex items-center gap-2">
          <motion.div
            initial={{ rotate: -180, opacity: 0 }}
            animate={{ rotate: 0, opacity: 1 }}
            transition={{ duration: 1, ease: "backOut" }}
          >
            <Sparkles className="w-8 h-8 text-indigo-400" />
          </motion.div>
          <span className="text-xl font-bold tracking-tighter bg-clip-text text-transparent bg-gradient-to-r from-indigo-400 to-purple-400">
            Lumina
          </span>
        </div>
        <div className="hidden md:flex items-center gap-8 text-sm font-medium text-slate-300">
          <a href="#features" className="hover:text-white transition-colors">Features</a>
          <a href="#solutions" className="hover:text-white transition-colors">Solutions</a>
          <a href="#pricing" className="hover:text-white transition-colors">Pricing</a>
        </div>
        <Button className="rounded-full bg-white text-black hover:bg-slate-200 transition-all duration-300 shadow-[0_0_20px_rgba(255,255,255,0.3)]">
          Get Started
        </Button>
      </nav>

      <main className="relative z-10 flex flex-col items-center justify-center px-4 pt-20 pb-32 mx-auto max-w-7xl">
        {/* Hero Section */}
        <section className="text-center max-w-4xl mx-auto mb-32">
          <motion.div
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.8, ease: "easeOut" }}
          >
            <div className="inline-flex items-center gap-2 px-3 py-1 text-sm font-medium rounded-full bg-slate-900/50 border border-slate-800 text-indigo-300 mb-8 backdrop-blur-md">
              <span className="flex h-2 w-2 rounded-full bg-indigo-500 animate-pulse"></span>
              Lumina V2.0 is now live
            </div>
            <h1 className="text-5xl md:text-7xl font-extrabold tracking-tight mb-8 leading-[1.1]">
              Experience the Future of <br className="hidden md:block" />
              <span className="bg-clip-text text-transparent bg-gradient-to-r from-indigo-400 via-purple-400 to-pink-400">
                Digital Magnificence
              </span>
            </h1>
            <p className="text-lg md:text-xl text-slate-400 mb-10 max-w-2xl mx-auto leading-relaxed">
              We&apos;ve crafted a platform so advanced, it feels like magic. Seamlessly integrate, instantly deploy, and scale infinitely with breathtaking design.
            </p>

            <div className="flex flex-col sm:flex-row items-center justify-center gap-4">
              <Button
                size="lg"
                className="rounded-full h-14 px-8 text-base bg-indigo-600 hover:bg-indigo-500 text-white border border-indigo-400/20 shadow-[0_0_30px_rgba(79,70,229,0.3)] hover:shadow-[0_0_50px_rgba(79,70,229,0.5)] transition-all duration-500 group"
              >
                Start Free Trial
                <ArrowRight className="ml-2 w-4 h-4 group-hover:translate-x-1 transition-transform" />
              </Button>
              <Button
                variant="outline"
                size="lg"
                className="rounded-full h-14 px-8 text-base border-slate-700 hover:bg-slate-800/50 hover:text-white backdrop-blur-sm"
              >
                View Documentation
              </Button>
            </div>
          </motion.div>
        </section>

        {/* Interactive Features Dashboard */}
        <section id="features" className="w-full pt-16">
          <div className="text-center mb-16">
            <h2 className="text-3xl md:text-4xl font-bold mb-4">Discover the Ecosystem</h2>
            <p className="text-slate-400">Everything you need, wrapped in an elegant interface.</p>
          </div>

          <div className="grid grid-cols-1 lg:grid-cols-12 gap-8">
            {/* Feature Selection (Cards) */}
            <div className="lg:col-span-5 flex flex-col gap-4">
              {features.map((feature, index) => (
                <motion.div
                  key={feature.id}
                  initial={{ opacity: 0, x: -20 }}
                  whileInView={{ opacity: 1, x: 0 }}
                  viewport={{ once: true }}
                  transition={{ duration: 0.5, delay: index * 0.1 }}
                >
                  <Card
                    className={`cursor-pointer transition-all duration-300 border-slate-800/50 backdrop-blur-xl ${
                      activeFeature.id === feature.id
                        ? "bg-slate-800/80 border-indigo-500/50 shadow-[0_0_30px_rgba(79,70,229,0.15)] transform scale-[1.02]"
                        : "bg-slate-900/40 hover:bg-slate-800/60 hover:border-slate-700"
                    }`}
                    onClick={() => setActiveFeature(feature)}
                  >
                    <CardHeader className="flex flex-row items-center gap-4 pb-2">
                      <div className={`p-3 rounded-xl ${activeFeature.id === feature.id ? 'bg-indigo-500/20' : 'bg-slate-800'}`}>
                        {feature.icon}
                      </div>
                      <CardTitle className="text-xl text-slate-100">{feature.title}</CardTitle>
                    </CardHeader>
                    <CardContent>
                      <CardDescription className="text-slate-400 line-clamp-2">
                        {feature.description}
                      </CardDescription>
                    </CardContent>
                  </Card>
                </motion.div>
              ))}
            </div>

            {/* Feature Details (Interactive Display Panel) */}
            <div className="lg:col-span-7">
              <motion.div
                layoutId="dashboard-panel"
                className="relative h-full min-h-[400px] rounded-3xl border border-slate-800/60 bg-slate-900/50 backdrop-blur-2xl p-8 overflow-hidden"
              >
                {/* Decorative background gradient tied to active feature */}
                <div className="absolute top-0 right-0 w-64 h-64 bg-indigo-500/10 rounded-full blur-3xl" />

                <AnimatePresence mode="wait">
                  <motion.div
                    key={activeFeature.id}
                    initial={{ opacity: 0, y: 10 }}
                    animate={{ opacity: 1, y: 0 }}
                    exit={{ opacity: 0, y: -10 }}
                    transition={{ duration: 0.3 }}
                    className="relative z-10 h-full flex flex-col"
                  >
                    <div className="flex items-center gap-4 mb-6">
                       <div className="p-4 rounded-2xl bg-slate-800/50 border border-slate-700">
                          {activeFeature.icon}
                       </div>
                       <div>
                         <h3 className="text-2xl font-bold text-white">{activeFeature.title}</h3>
                         <span className="text-indigo-400 text-sm font-medium">Active Module</span>
                       </div>
                    </div>

                    <p className="text-slate-300 text-lg mb-8 leading-relaxed">
                      {activeFeature.description}
                    </p>

                    <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-8">
                      <div className="space-y-4">
                        <h4 className="text-sm font-semibold text-slate-500 uppercase tracking-wider">Capabilities</h4>
                        <ul className="space-y-3">
                          {activeFeature.details.map((detail, idx) => (
                            <li key={idx} className="flex items-start gap-3">
                              <CheckCircle2 className="w-5 h-5 text-emerald-400 shrink-0 mt-0.5" />
                              <span className="text-slate-300">{detail}</span>
                            </li>
                          ))}
                        </ul>
                      </div>

                      <div className="space-y-4">
                         <h4 className="text-sm font-semibold text-slate-500 uppercase tracking-wider">Live Metrics</h4>
                         <div className="grid grid-cols-2 gap-3">
                            {Object.entries(activeFeature.metrics).map(([key, value]) => (
                              <div key={key} className="bg-slate-950/50 rounded-xl p-4 border border-slate-800">
                                <div className="text-xs text-slate-500 uppercase mb-1">{key}</div>
                                <div className="text-xl font-bold text-white">{value as React.ReactNode}</div>
                              </div>
                            ))}
                         </div>
                      </div>
                    </div>

                    <div className="mt-auto pt-6 border-t border-slate-800/50 flex justify-between items-center">
                      <div className="flex items-center gap-2 text-sm text-slate-400">
                        <div className="w-2 h-2 rounded-full bg-emerald-500 animate-pulse" />
                        System Operational
                      </div>
                      <Button variant="ghost" className="text-indigo-400 hover:text-indigo-300 hover:bg-indigo-500/10">
                        View Full Report <ArrowRight className="ml-2 w-4 h-4" />
                      </Button>
                    </div>
                  </motion.div>
                </AnimatePresence>
              </motion.div>
            </div>
          </div>
        </section>

        {/* Placeholder Sections to prevent dead links */}
        <section id="solutions" className="w-full py-32 text-center">
            <h2 className="text-3xl md:text-4xl font-bold mb-4 text-slate-500">Solutions Module Loading...</h2>
        </section>

        <section id="pricing" className="w-full py-32 text-center">
            <h2 className="text-3xl md:text-4xl font-bold mb-4 text-slate-500">Pricing Engine Optimizing...</h2>
        </section>
      </main>
    </div>
  );
}
