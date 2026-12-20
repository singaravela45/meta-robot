# Flashing, booting and accessing the web interface

## 6. Flash the image to the microSD card

Flash the extracted WIC image onto the 32 GB microSD card intended for the Raspberry Pi 4. Two methods can be used.

### 6.1 Method 1: Balena Etcher (GUI)

Balena Etcher provides a graphical interface for flashing images to SD cards and USB drives, and verifies the image after flashing.

1. Download and install Balena Etcher on the Ubuntu host.
2. Insert the 32 GB microSD card into the card reader.
3. Select **Flash from file** and choose the extracted image.
4. Select the microSD card as the target device.
5. Click **Flash** to begin writing the image.
6. Wait for flashing and verification to complete, then safely eject the SD card.

### 6.2 Method 2: the Linux `dd` command

First, identify the microSD card device:

```bash
lsblk
```

Example output:

```text
NAME    SIZE TYPE MOUNTPOINTS
sda     32G  disk
├─sda1  512M part /media/user/boot
└─sda2  31.5G part /media/user/rootfs
```

In this example `/dev/sda` is the microSD card. The actual device name may differ on your system.

Unmount any mounted partitions before flashing:

```bash
sudo umount /dev/sda1 /dev/sda2
```

Write the WIC image to the entire SD card:

```bash
sudo dd \
    if=robot-image-raspberrypi4-64.rootfs.wic \
    of=/dev/sda \
    bs=4M \
    status=progress \
    conv=fsync
```

After the command completes, run:

```bash
sync
```

:::{warning}
Precautions when using `dd`:

- Verify the SD card device with `lsblk` before running the command.
- Use the whole device (for example `/dev/sda`), not an individual partition (such as `/dev/sda1`).
- Do not assume that `/dev/sda` is always the SD card. Device names can change.
- Selecting the wrong device can permanently overwrite data on another disk.
- Do not remove the SD card until the write and synchronization have completed.
:::

## 7. Boot the Raspberry Pi

1. Safely remove the microSD card from the host system.
2. Insert the card into the Raspberry Pi 4.
3. Connect the motor driver and the required hardware connections.
4. Power the Raspberry Pi using the 5 V, 3 A USB Type-C power supply.
5. Allow the system to boot.

The custom Yocto image starts the Drivebot applications automatically during boot. The Raspberry Pi connects to the configured Wi-Fi network without manual network configuration.

## 8. Access the Drivebot web interface

Once the Raspberry Pi has finished booting, connect to it with the USB-to-TTL serial cable to find its IP address.

- Connect the USB-to-TTL adapter to the Raspberry Pi UART.
- Connect TX to RX, RX to TX, and GND to GND.
- Use a 3.3 V-compatible UART adapter.

(See [Wiring](wiring.md) for the pin table.) On the host:

```bash
sudo picocom /dev/ttyUSB0 -b 115200
```

Log in as `root`, then note the IP address:

```bash
ip a show wlan0
```

From a laptop or smartphone connected to the same Wi-Fi network, open a web browser and go to:

```text
http://<RASPBERRY_PI_IP_ADDRESS>:8080
```

Replace the placeholder with the Raspberry Pi's IP address. The Drivebot control page should load in the browser.

![Drivebot control page](images/web-ui.png)

The controls let you:

- Move the robot forward.
- Move the robot backward.
- Pivot left.
- Pivot right.
