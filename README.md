# Gym Management System | Academic Coursework 🏋️‍♂️

A desktop-based management application engineered in Java utilizing Swing for the Graphical User Interface (GUI). This platform models operational workflows for a fitness facility, featuring automated member tracking, tiered subscription tiers, and financial transaction processing.

## 🛠️ Core Technical Features
- **Object-Oriented Architecture:** Implements robust inheritance and abstraction hierarchies using a core `GymMember` blueprint extended by specialized `RegularMember` and `PremiumMember` subsystems.
- **Dynamic GUI Design:** Built utilizing Java Swing and a `CardLayout` management system to ensure seamless, real-time interface navigation between administrative modules.
- **Operational Logic:** Programmed client modules for automated attendance tracing, loyalty point computation engines, full/partial due payments, and targeted plan upgrades.
- **Data Persistence:** Utilizes Java File I/O buffering operations (`BufferedWriter` / `BufferedReader`) to read and write formatted member records straight to an external text-file registry.

## 📁 Repository Blueprint
- `GymGUI.java` - Controls the primary graphical user interface, event listeners, and form validations.
- `GymMember.java` - The abstract parent class handling baseline attributes and membership state structures.
- `RegularMember.java` - Subclass managing baseline plan structures, upgrade eligibilities, and member status reverts.
- `PremiumMember.java` - Subclass managing dedicated trainer assignments, calculation parameters, and payment structures.
