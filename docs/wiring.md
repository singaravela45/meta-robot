# Hardware and wiring

One L298N drives all four wheels as a skid-steer pair: the two left motors share one channel and the two right motors share the other.

## Parts

- Raspberry Pi 4, powered separately (power bank or USB-C supply)
- One L298N motor driver
- Four DC motors, two per side
- Motor power supply: select a battery according to the DC motors' rated operating voltage and current requirements. Account for the voltage drop across the L298N when checking the voltage available to the motors. Do not automatically increase the battery voltage by 2 V, as this could exceed the motors' rated voltage.

## Pi to L298N

| L298N pin | Pi GPIO (BCM) | Header pin |
|---|---|---|
| IN1 | GPIO17 | 11 |
| IN2 | GPIO27 | 13 |
| IN3 | GPIO22 | 15 |
| IN4 | GPIO23 | 16 |
| GND | GND | 6 |

## Motors and power

| Connection | Goes to |
|---|---|
| OUT1 and OUT2 | Both left motors in parallel (same polarity) |
| OUT3 and OUT4 | Both right motors in parallel (same polarity) |
| Battery + | L298N 12V terminal |
| Battery - | L298N GND terminal |
| L298N GND | Pi GND (pin 6), so the grounds are common |

:::{important}
1. Do not connect the L298N 5V terminal to the Pi. Power the Pi separately.
2. Each L298N channel is rated for about 2 A. Two motors in parallel draw double, and more when stalled. Check the stall current of your motors.
3. Pivot turns drag all four wheels sideways and draw the most current, so use a battery that can supply it.
4. Test with the wheels off the ground first. If a side runs backward on "forward", set `INVERT_LEFT` or `INVERT_RIGHT` to `True` in `robot_controller.py`, or change the polarity of the motors for both the front and back wheel.
:::

## USB-to-TTL serial connection

Connect the USB-to-TTL converter to the Raspberry Pi 4 GPIO header.

| USB-to-TTL converter | Raspberry Pi 4 GPIO |
|---|---|
| TXD | GPIO15 (RXD), pin 10 |
| RXD | GPIO14 (TXD), pin 8 |
| GND | GND, pin 6 |

:::{note}
TXD must be connected to RXD, RXD must be connected to TXD, and GND to GND.
:::
