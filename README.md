# CSGClickSystem

**CSGClickSystem** is a definition of clickers and clicker holes, that are usefull for creating 3D printed parts that can be easily connected. CSGClickSystem is dependent on [JavaCSG](https://github.com/abstractica-org/JavaCSG)

## Getting Started

Add CSGClickSystem to your project using Maven or Gradle.

**Maven Example:**

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.github.abstractica-org</groupId>
        <artifactId>CSGClickSystem</artifactId>
        <version>v0.2.0</version>
    </dependency>
</dependencies>
```

**Gradle Example:**

```gradle
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    implementation 'com.github.abstractica-org:CSGClickSystem:v0.2.0'
}
```
## Plain ends

`getDoubleClicker(sideALength, sideAClicks, sideBLength, sideBClicks, extraMiddleHeadLength)` makes a double clicker
where each end is either a clicking end or a plain (non-clicking) end that slides freely in a hole;
`getDoubleClicker(a, b, extra)` is unchanged and means both ends click. The plain end's fit is set per system by
`plainEndRadialClearance` (to the hole's round sides) and `plainEndFlatClearance` (total, across the flats) in
`ClickerDimensions`; all three factory systems use 0.275 mm and 0.4 mm, proven in print with `system_12_8_6_medium`.
See `examples/PlainEndExample`.

## Contributing

Contributions are welcome! If you have ideas for enhancements, bug fixes, or additional features, feel free to open an issue or create a pull request.

## Licence

Apache License 2.0 — see LICENSE. Copyright 2025-2026 Tog Grundtvig.
