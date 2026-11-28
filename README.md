# Trident Util (Fabric 1.21.11)

Mod độc lập, tách từ module "Trident Util" trong source Anubis 1.0 (GPL-3.0).

- Dùng trident riptide ngoài nước / ngoài mưa (No Water)
- Giảm thời gian nạp tối thiểu (Charge Scale: 0.0 = nhanh nhất, 1.0 = vanilla)

## Build
    ./gradlew build        (cần Java 21 + internet)
File jar nằm ở build/libs/trident-util-1.0.0+mc1.21.11.jar (không lấy file -sources).

## Dùng
- Phím R: bật/tắt (đổi trong Controls)
- /tridentutil toggle | /tridentutil nowater <true|false> | /tridentutil scale <0.0-1.0>
- Config: .minecraft/config/tridentutil.json
Cần Fabric Loader >= 0.16 và Fabric API.
