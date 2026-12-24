# Hardware and Host Environment

## Host Development Environment

The following are the recommended host development environment
requirements for building the Drivebot Yocto image, based on the Yocto
Project 5.3.1 documentation.

  Parameter             Official requirement
  --------------------- --------------------------------------------------------
  Operating system      Ubuntu 24.04 LTS (64-bit)  
  System architecture   x86_64 GNU/Linux  
  RAM                   Minimum 32 GB  
  Processor             Multi-core 64-bit processor (16 CPU cores recommended)  
  Free disk space       Minimum 140 GB  
  Git                   Version 1.8.3.1 or later  
  Python                Version 3.9.0 or later  
  GCC                   Version 10.1 or later  
  GNU Make              Version 4.0 or later  
  GNU tar               Version 1.28 or later  

**Note:** Host requirements vary by Yocto Project release. Check the
system requirements for the exact release used by the project before
treating these values as mandatory.

## Hardware Requirements

The following hardware components were used to build and operate the
Drivebot robot.

### Main Components

-   **Target device:** Raspberry Pi 4 Model B (4 GB RAM)
-   **Storage:** 32 GB microSD card
-   **Motor driver:** L298N dual H-bridge motor driver
-   **Motors:** Four DC motors with four wheels
-   **Chassis:** Four-wheel robot chassis

### Power Supply

-   **Raspberry Pi power supply:** USB Type-C, 5 V / 3 A, or a
    compatible power bank.
-   **Motor battery:** Three 3.7 V, 3000 mAh rechargeable
    lithium-ion (18650) cells.
-   **Battery holders:** 18650 lithium-ion battery holders.

### Accessories and Connectivity

-   Jumper wires
-   KJ 6882 USB-to-3-pin TTL serial cable (3.3 V)
-   microSD card reader

## Official Yocto Project References

-   [Yocto Project 5.3.1 -- System
    Requirements](https://docs.yoctoproject.org/5.3.1/ref-manual/system-requirements.html)
-   [Yocto Project 5.3.1 -- Quick Build
    Guide](https://docs.yoctoproject.org/5.3.1/brief-yoctoprojectqs/index.html)
