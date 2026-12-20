# Setup and build guide

## 1. Prepare the Yocto build environment

Install the required packages and dependencies on the Ubuntu host system.

### 1.1 Update the Ubuntu system

```bash
sudo apt update && sudo apt upgrade -y
```

### 1.2 Install required packages

Install the development tools and dependencies required for the Yocto build environment:

```bash
sudo apt install -y \
    bc build-essential chrpath cpio diffstat \
    gawk git texinfo wget gdisk python3 python3-pip picocom
```

These packages provide the basic utilities required for source control, compilation, build processing, disk-image handling and Python-based tooling.

## 2. Clone the project repository

Create a project directory on the Ubuntu host and clone the `meta-robot` repository.

```bash
mkdir -p ~/projects
cd ~/projects
git clone https://github.com/singaravela45/meta-robot.git
```

## 3. Configure the Yocto build environment

### 3.1 Building with KAS

The Drivebot project uses KAS (a setup tool for BitBake-based projects) to simplify the Yocto build process. Instead of manually cloning the required Yocto layers and configuring the build environment, KAS handles the following tasks automatically:

- Clones the required Yocto layers and repositories.
- Configures the target machine and distribution.
- Generates the `bblayers.conf` and `local.conf` files.
- Applies the project-specific build configurations.
- Invokes BitBake to build the target image.

The project uses two KAS configuration files:

| Configuration file | Purpose |
|---|---|
| `kas-robot.yml` | General Yocto build configuration: machine, layers, distribution and image settings |
| `kas-wifi.yml` | Wi-Fi-specific configuration |

The Wi-Fi configuration is maintained separately because it contains network credentials that should not be committed to the Git repository.

### 3.2 Install KAS

Install KAS on the Ubuntu development host using Python's package manager:

```bash
pip install kas
```

Verify the installation:

```bash
kas --version
```

:::{note}
If the system uses an externally managed Python environment, install KAS inside a Python virtual environment.
:::

### 3.3 General build configuration

The `kas-robot.yml` file contains the common build configuration required for the Drivebot image. It defines the target machine, Yocto layers, repositories, distribution and image build target. The target machine is:

```yaml
machine: raspberrypi4-64
```

`kas-robot.yml` does not require modification for the normal setup process unless a different target or build configuration is required.

### 3.4 Configure Wi-Fi settings

The Drivebot image is configured to connect to a Wi-Fi network automatically during startup. To avoid exposing personal or environment-specific Wi-Fi credentials in the public Git repository, the Wi-Fi configuration is kept in a separate KAS file. A template named `kas-wifi.yml.example` is provided in the repository.

**Step 1: Create the Wi-Fi configuration file.** From the project directory, copy the example configuration:

```bash
cp kas-wifi.yml.example kas-wifi.yml
```

This creates a local configuration file that can be customized without modifying the original template.

:::{note}
`kas-wifi.yml` is excluded from Git tracking and will not be committed or pushed to the repository.
:::

**Step 2: Edit the Wi-Fi configuration file.**

```bash
nano kas-wifi.yml
```

Locate the Wi-Fi configuration variables and replace the example values with the credentials of the network that the Raspberry Pi will use:

```yaml
header:
  version: 14
local_conf_header:
  wifi-config: |
    WIFI_SSID = "YourNetworkName"
    WIFI_PSK = "Your64CharacterHexPSK"
    WIFI_COUNTRY = "IN"
```

**Step 3: Generate the Wi-Fi PSK.** Instead of storing the plain-text Wi-Fi password in the configuration file, generate a 64-character hexadecimal PSK with the `wpa_passphrase` utility:

```bash
wpa_passphrase "YourNetworkName" "yourpassword"
```

The command generates output similar to:

```text
network={
    ssid="YourNetworkName"
    #psk="yourpassword"
    psk=0123456789abcdef0123456789abcdef0123456789abcdef0
}
```

Copy the hexadecimal value from the `psk=` line. The hexadecimal PSK must contain exactly 64 characters.

:::{important}
1. The generated PSK depends on both the Wi-Fi SSID and password. The SSID must match the network name exactly, including uppercase and lowercase letters and spaces.
2. If the Wi-Fi network name or password changes, generate a new PSK.
3. Make sure the PSK is copied completely and contains exactly 64 hexadecimal characters.
4. Do not commit `kas-wifi.yml` to Git, as it contains network-specific credentials.
5. To avoid exposing the plain-text password in shell history, run the command without the password and enter it when prompted:

   ```bash
   wpa_passphrase "YourNetworkName"
   ```
:::

## 4. Build the custom Yocto image

Once both KAS configuration files are prepared, run from the project directory:

```bash
kas build kas-robot.yml:kas-wifi.yml
```

This combines the general project configuration from `kas-robot.yml` with the local Wi-Fi configuration from `kas-wifi.yml`. KAS then prepares the build environment, configures the required layers and build variables, and invokes BitBake to generate the custom Drivebot image.

### 4.1 Build configuration overview

| Setting | Configuration |
|---|---|
| Machine | `raspberrypi4-64` |
| Distribution | `poky` |
| Build target | `robot-image` |
| Yocto release | `wrynose` |
| BitBake version | 2.18 |
| Init system | systemd |
| Network support | Wi-Fi distro feature enabled |
| Image formats | `wic.bz2`, `wic.bmap` |
| License configuration | `synaptics-killswitch` (for Raspberry Pi Wi-Fi firmware) |

The configuration includes the following Yocto layers and repositories:

- BitBake
- OpenEmbedded Core (`meta`)
- Meta Yocto (`meta-poky`)
- Meta OpenEmbedded (`meta-oe`, `meta-python`)
- Meta Raspberry Pi (`meta-raspberrypi`)
- Meta Robot (`meta-robot`)

The required layers use the project's `wrynose` branch.

### 4.2 Reuse existing Yocto build artifacts

The initial Yocto build can take considerable time because the required source packages and dependencies need to be downloaded and compiled. If a base Yocto image has already been built on the host, its existing download and shared-state cache directories can be reused to reduce build time:

- **Downloads directory (`DL_DIR`):** stores downloaded source archives and other fetched files.
- **Shared-state directory (`SSTATE_DIR`):** stores reusable build artifacts, allowing BitBake to avoid rebuilding components that are already available in the cache.

Point these variables at the corresponding directories of an existing Yocto build. This significantly reduces build time, particularly when multiple images share the same layers and dependencies.

:::{note}
Reusing the shared-state cache is most effective when the existing build artifacts are compatible with the current build configuration.
:::

## 5. Locate the generated image

After the build completes successfully, go to the deployment directory:

```bash
cd build/tmp/deploy/images/raspberrypi4-64/
```

Locate the generated image `robot-image-raspberrypi4-64.rootfs.wic.bz2`. This is the compressed WIC disk image generated by the Yocto build. The `.wic` format is a complete disk image containing the partitions and filesystem layout for the Raspberry Pi.

### 5.1 Extract the compressed image

The image is compressed with Bzip2. To extract it:

```bash
bzip2 -d robot-image-raspberrypi4-64.rootfs.wic.bz2
```

This leaves `robot-image-raspberrypi4-64.rootfs.wic` in the same directory, ready to be written to the microSD card.
