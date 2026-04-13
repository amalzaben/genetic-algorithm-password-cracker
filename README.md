# 🧬 Genetic Algorithm Password Cracker

## 📌 Overview

This project implements a **Genetic Algorithm (GA)** to solve a 32-bit passcode cracking problem by evolving candidate solutions until the correct binary sequence is found.

---

## 🎯 Problem

Given a randomly generated **32-bit binary passcode**, the goal is to find the exact match using a Genetic Algorithm instead of brute-force search.

---

## ⚙️ Approach

* Chromosome: 32-bit binary string
* Fitness: number of matching bits with target
* Selection: tournament selection + elitism
* Crossover: single-point crossover
* Mutation: bit-flip with probability

---

## 📈 Key Results

* Successfully converged to the correct passcode in all runs
* Convergence achieved in ~10 generations and ~20 ms 
* Best performance achieved with:

  * Mutation rate ≈ 0.01
  * Crossover rate ≈ 0.9
  * Larger population sizes improved convergence

---

## 🧠 Key Insights

* Moderate mutation balances exploration vs exploitation
* Higher crossover improves convergence speed
* Larger populations increase solution quality but cost more computation

---

## ⚙️ Tech Stack

* Java (or your language)
* Core algorithms (no external GA libraries)

---

## 📁 Files

* `code/` → Source code
* `report.pdf` → Full analysis and experiments

