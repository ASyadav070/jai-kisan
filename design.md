# 🌾 Farming Tools — Design Document
**Project:** Crop Health Monitoring App  
**Platform:** Android (minSdk 26, targetSdk 34)  
**Language:** Java  
**UI System:** Material Design 3 (Material You)  
**Feature Module:** `farming_tools`  
**Package:** `com.crophealth.farmingtools`  
**Localization:** Bilingual — English + Hindi (Devanagari script) on all labels

---

## 1. Design Analysis (Extracted from UI Screenshots)

All screens across the Farming Tools feature share a consistent visual language observed in the provided screenshots:

### 1.1 Global Color Palette

| Role | Color | Hex | Usage |
|------|-------|-----|-------|
| TopAppBar Background | Terracotta / Warm Orange | `#E07854` | All screen app bars |
| TopAppBar Text / Icons | Near Black | `#1A1A1A` | Back arrow, title text |
| Screen Background | Warm Beige / Cream | `#E5E5D8` | All screen backgrounds |
| Card Surface | Pure White | `#FFFFFF` | All content cards |
| Card Shadow | Soft black, 15% alpha | — | Subtle drop shadow under cards |
| Primary Action (Green) | Forest Green | `#2E7D32` | Fertilizer CTA button, Go Back button |
| Secondary Action (Blue) | Royal Blue | `#1565C0` | Yield Estimator CTA button |
| Icon - Fertilizer | Leaf Green | `#388E3C` | Fertilizer Calculator icon |
| Icon - Yield | Cobalt Blue | `#1976D2` | Yield Estimator icon |
| Icon - Irrigation | Sky Blue | `#0288D1` | Irrigation Planner icon |
| Icon - Cost | Burnt Orange | `#E64A19` | Cost Calculator icon |
| Input Border | Light Gray | `#BDBDBD` | Dropdown and text field borders |
| Input Background | White | `#FFFFFF` | Text fields and dropdowns |
| Body Text | Dark Charcoal | `#212121` | Primary labels, card titles |
| Secondary Text (Hindi) | Medium Gray | `#757575` | Hindi subtitle labels |
| Coming Soon Text | Dark Charcoal | `#212121` | Title |
| Coming Soon Subtitle | Medium Gray | `#616161` | Bilingual subtitle |

### 1.2 Typography

All text is **bilingual**: English label on top (bold/medium), Hindi (Devanagari) subtitle below (lighter weight, smaller size).

| Element | Size | Weight | Color |
|---------|------|--------|-------|
| TopAppBar Title (English / Hindi combined) | 20sp | Bold (700) | `#1A1A1A` |
| Card Title (English) | 18sp | Bold (700) | `#212121` |
| Card Subtitle (Hindi) | 14sp | Regular (400) | `#757575` |
| Section Label (English) | 14sp | SemiBold (600) | `#212121` |
| Section Label (Hindi suffix) | 14sp | Regular (400) | `#424242` |
| Button Text | 16sp | SemiBold (600) | `#FFFFFF` |
| Input Placeholder | 14sp | Regular (400) | `#9E9E9E` |
| Dialog Title | 22sp | Bold (700) | `#212121` |

**Font:** Use system default (`sans-serif`) for maximum Devanagari script compatibility. Do NOT override with custom fonts that may break Hindi rendering.

### 1.3 Shape & Corner Radius

| Component | Corner Radius |
|-----------|--------------|
| Tool Grid Cards | `20dp` all corners |
| Dialog / Full Cards | `20dp` all corners |
| CTA Buttons (pill shape) | `50dp` (fully rounded) |
| Text Input Fields | `12dp` all corners |
| Dropdown Fields | `12dp` all corners |
| "Go Back" Button | `50dp` (fully rounded) |

### 1.4 Spacing & Layout

- **Screen padding:** `16dp` horizontal, `20dp` top
- **Grid gap between cards:** `16dp`
- **Card internal padding:** `24dp` all sides
- **Between label and input:** `8dp`
- **Between input fields:** `16dp`
- **Between last input and CTA button:** `20dp`
- **Card icon size:** `56dp x 56dp`
- **Icon-to-title gap:** `16dp`
- **Title-to-subtitle gap:** `6dp`

---

## 2. Screen Inventory & Specifications

---

### Screen 1: Farming Tools Hub (`FarmingToolsActivity`)

**File:** `activity_farming_tools.xml`

#### Layout Structure

```
Root: CoordinatorLayout (background: #E5E5D8)
│
├── MaterialToolbar (TopAppBar)
│   ├── navigationIcon: ic_arrow_back (24dp, color #1A1A1A)
│   └── title: "Farming Tools / खेती उपकरण"
│       (Single string, slash separator, same line, Bold 20sp)
│
└── NestedScrollView
    └── GridLayout (2 columns, 16dp gap, 16dp horizontal padding, 20dp top padding)
        ├── ToolCard: Fertilizer Calculator
        ├── ToolCard: Yield Estimator
        ├── ToolCard: Irrigation Planner
        └── ToolCard: Cost Calculator
```

#### TopAppBar Spec

```xml
<com.google.android.material.appbar.MaterialToolbar
    android:id="@+id/toolbar"
    android:layout_width="match_parent"
    android:layout_height="?attr/actionBarSize"
    android:background="#E07854"
    android:elevation="0dp"
    app:navigationIcon="@drawable/ic_arrow_back"
    app:navigationIconTint="#1A1A1A"
    app:title="Farming Tools / खेती उपकरण"
    app:titleTextColor="#1A1A1A"
    app:titleTextAppearance="@style/TextAppearance.ToolbarTitle" />
```

- No elevation or shadow on toolbar — flat appearance
- No subtitle used in toolbar — bilingual combined in title string with ` / ` separator
- Back arrow navigates to the previous screen via `finish()`

#### Tool Grid Card Spec

Each tool is a `MaterialCardView` inside a 2-column `GridLayout`:

```xml
<com.google.android.material.card.MaterialCardView
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    app:cardBackgroundColor="#FFFFFF"
    app:cardCornerRadius="20dp"
    app:cardElevation="4dp"
    app:rippleColor="?attr/colorControlHighlight"
    android:clickable="true"
    android:focusable="true">

    <LinearLayout
        android:orientation="vertical"
        android:gravity="center"
        android:padding="24dp">

        <!-- Tool Icon -->
        <ImageView
            android:layout_width="56dp"
            android:layout_height="56dp"
            android:src="@drawable/ic_tool_name"
            app:tint="@color/icon_tool_color" />

        <!-- English Title -->
        <TextView
            android:text="Fertilizer Calculator"
            android:textSize="18sp"
            android:textStyle="bold"
            android:textColor="#212121"
            android:gravity="center"
            android:layout_marginTop="16dp" />

        <!-- Hindi Subtitle -->
        <TextView
            android:text="उर्वरक कैलकुलेटर"
            android:textSize="14sp"
            android:textColor="#757575"
            android:gravity="center"
            android:layout_marginTop="6dp" />

    </LinearLayout>
</com.google.android.material.card.MaterialCardView>
```

#### Tool Card Definitions

| Tool | English Title | Hindi Subtitle | Icon | Icon Color |
|------|--------------|----------------|------|-----------|
| 1 | Fertilizer Calculator | उर्वरक कैलकुलेटर | `ic_sprout` (plant leaf) | `#388E3C` |
| 2 | Yield Estimator | उपज अनुमानक | `ic_trending_up` (upward arrow) | `#1976D2` |
| 3 | Irrigation Planner | सिंचाई योजनाकार | `ic_water_drop` (water drops) | `#0288D1` |
| 4 | Cost Calculator | लागत कैलकुलेटर | `ic_calculate` (calculator) | `#E64A19` |

#### Java — Click Navigation

```java
// FarmingToolsActivity.java
public class FarmingToolsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farming_tools);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        MaterialCardView cardFertilizer = findViewById(R.id.card_fertilizer);
        MaterialCardView cardYield      = findViewById(R.id.card_yield);
        MaterialCardView cardIrrigation = findViewById(R.id.card_irrigation);
        MaterialCardView cardCost       = findViewById(R.id.card_cost);

        cardFertilizer.setOnClickListener(v ->
            startActivity(new Intent(this, FertilizerCalculatorActivity.class)));
        cardYield.setOnClickListener(v ->
            startActivity(new Intent(this, YieldEstimatorActivity.class)));
        cardIrrigation.setOnClickListener(v ->
            startActivity(new Intent(this, ComingSoonActivity.class)));
        cardCost.setOnClickListener(v ->
            startActivity(new Intent(this, ComingSoonActivity.class)));
    }
}
```

---

### Screen 2: Fertilizer Calculator (`FertilizerCalculatorActivity`)

**File:** `activity_fertilizer_calculator.xml`  
**Trigger:** Tap on "Fertilizer Calculator" card

#### Visual Design

- Same terracotta TopAppBar as hub screen
- Content is a **single large white card** centered on the beige background
- Card margin: `16dp` horizontal, `24dp` top
- Card corner radius: `20dp`, elevation: `4dp`

#### Card Content Layout

```
White Card (20dp radius, 24dp padding)
│
├── Row: Title + Close Button
│   ├── TextView: "Fertilizer Calculator"  (22sp Bold #212121)
│   └── ImageButton: X close icon (24dp, #757575) → finish()
│
├── [20dp gap]
│
├── Label: "Crop Type / फसल का प्रकार"  (14sp SemiBold #212121)
│
├── [8dp gap]
│
├── AutoCompleteTextView (Exposed Dropdown)
│   style: OutlinedBox, cornerRadius: 12dp
│   hint: "Select Crop / फसल चुनें"
│   trailingIcon: chevron_down
│
├── [16dp gap]
│
├── Label: "Land Area (acres) / भूमि क्षेत्र (एकड़)"  (14sp SemiBold #212121)
│
├── [8dp gap]
│
├── TextInputEditText
│   style: OutlinedBox, cornerRadius: 12dp
│   inputType: numberDecimal
│   hint: "Enter area in acres"
│
├── [20dp gap]
│
└── MaterialButton: "Calculate / गणना करें"
    width: match_parent
    cornerRadius: 50dp (pill)
    backgroundColor: #2E7D32
    textColor: #FFFFFF
    textSize: 16sp SemiBold
```

#### Close Button Behavior

The close (×) button in the top-right corner of the card calls `finish()` and returns to the hub. It is a custom `ImageButton` inside the card layout — NOT the system back button.

#### Input Styling

```xml
<style name="Widget.App.TextInputLayout.OutlinedBox"
       parent="Widget.Material3.TextInputLayout.OutlinedBox">
    <item name="boxCornerRadiusTopStart">12dp</item>
    <item name="boxCornerRadiusTopEnd">12dp</item>
    <item name="boxCornerRadiusBottomStart">12dp</item>
    <item name="boxCornerRadiusBottomEnd">12dp</item>
    <item name="boxStrokeColor">#BDBDBD</item>
    <item name="boxStrokeWidth">1dp</item>
    <item name="hintTextColor">#9E9E9E</item>
</style>
```

#### Crop Dropdown Options

```java
String[] crops = {
    "Wheat / गेहूं",
    "Rice / चावल",
    "Maize / मक्का",
    "Cotton / कपास",
    "Sugarcane / गन्ना",
    "Soybean / सोयाबीन",
    "Mustard / सरसों",
    "Potato / आलू"
};
```

#### Calculate Button

```xml
<com.google.android.material.button.MaterialButton
    android:id="@+id/btn_calculate"
    android:layout_width="match_parent"
    android:layout_height="52dp"
    android:text="Calculate / गणना करें"
    android:textSize="16sp"
    android:textStyle="bold"
    android:textColor="#FFFFFF"
    app:backgroundTint="#2E7D32"
    app:cornerRadius="50dp"
    app:rippleColor="#1B5E20" />
```

#### Validation & Calculation Logic

```java
// FertilizerCalculatorActivity.java
private void calculateFertilizer() {
    String crop = cropDropdown.getText().toString();
    String areaStr = areaInput.getText().toString();

    if (crop.isEmpty() || areaStr.isEmpty()) {
        Snackbar.make(rootView,
            "Please fill all fields / कृपया सभी फ़ील्ड भरें",
            Snackbar.LENGTH_SHORT).show();
        return;
    }

    double area = Double.parseDouble(areaStr);
    double nitrogen   = getFertilizerRate(crop, "N") * area;  // kg/acre
    double phosphorus = getFertilizerRate(crop, "P") * area;
    double potassium  = getFertilizerRate(crop, "K") * area;

    showResultCard(nitrogen, phosphorus, potassium, area);
}
```

#### Result Display

After calculation, expand a result section **within the same card** below the button (animated slide-down):

```
Result Card Section (animates in, green-tinted background)
┌────────────────────────────────────┐
│ Recommended Fertilizer             │  ← Title, #2E7D32
│                                    │
│ Nitrogen (N):      45 kg/acre      │
│ Phosphorus (P):    20 kg/acre      │
│ Potassium (K):     15 kg/acre      │
│                                    │
│ Total for 5 acres:                 │
│ N: 225 kg  P: 100 kg  K: 75 kg    │
│                                    │
│ [ Share Result / परिणाम साझा करें ]│  ← OutlinedButton, green border
└────────────────────────────────────┘
```

---

### Screen 3: Yield Estimator (`YieldEstimatorActivity`)

**File:** `activity_yield_estimator.xml`  
**Trigger:** Tap on "Yield Estimator" card

#### Design — Identical structure to Fertilizer Calculator with these differences:

| Element | Fertilizer Calculator | Yield Estimator |
|---------|----------------------|-----------------|
| Card Title | "Fertilizer Calculator" | "Yield Estimator" |
| Button Label | "Calculate / गणना करें" | "Estimate / अनुमान लगाएं" |
| Button Color | Forest Green `#2E7D32` | Royal Blue `#1565C0` |
| Button Ripple | Dark Green `#1B5E20` | Dark Blue `#0D47A1` |
| Result metric | N/P/K kg per acre | Quintals yield per acre |

#### CTA Button

```xml
<com.google.android.material.button.MaterialButton
    android:id="@+id/btn_estimate"
    android:layout_width="match_parent"
    android:layout_height="52dp"
    android:text="Estimate / अनुमान लगाएं"
    app:backgroundTint="#1565C0"
    app:cornerRadius="50dp"
    app:rippleColor="#0D47A1" />
```

#### Yield Calculation Logic

```java
private void estimateYield() {
    String crop = cropDropdown.getText().toString();
    double area = Double.parseDouble(areaInput.getText().toString());

    // Baseline yield in quintals/acre — from local lookup table
    double baseYield  = getBaseYield(crop);
    double totalYield = baseYield * area;

    showYieldResult(totalYield, area, crop);
}
```

---

### Screen 4: Coming Soon Placeholder (`ComingSoonActivity`)

**File:** `activity_coming_soon.xml`  
**Trigger:** Tap on "Irrigation Planner" or "Cost Calculator"  
**Reused for:** Any unimplemented tool

#### Layout

- Same terracotta TopAppBar
- Single white card centered on beige background
- Card margin: `16dp` horizontal, `24dp` top
- Corner radius: `20dp`, elevation: `4dp`

#### Card Content

```
White Card (centered, 24dp padding, 20dp radius)
│
├── [40dp top padding]
│
├── ImageView: construction barrier emoji / illustration
│   Size: 64dp x 64dp, centered
│
├── [20dp gap]
│
├── TextView: "Coming Soon"
│   22sp, Bold, #212121, gravity: center
│
├── [10dp gap]
│
├── TextView: "This tool is under development / यह उपकरण विकास में है"
│   14sp, Regular, #616161, gravity: center, multiline
│
├── [28dp gap]
│
└── MaterialButton: "Go Back / वापस जाएं"
    cornerRadius: 50dp (pill)
    backgroundColor: #4A7C59
    textColor: #FFFFFF
    layout_width: wrap_content  ← NOT full width
    paddingHorizontal: 32dp
    height: 48dp
    layout_gravity: center
```

**Critical:** The Go Back button is `wrap_content` wide and centered — it is NOT full-width. This visually distinguishes it from the CTA buttons in tool screens.

#### Java

```java
// ComingSoonActivity.java
public class ComingSoonActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coming_soon);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        MaterialButton btnGoBack = findViewById(R.id.btn_go_back);
        btnGoBack.setOnClickListener(v -> finish());
    }
}
```

---

## 3. Shared XML Resources

### 3.1 `res/values/colors.xml`

```xml
<resources>
    <!-- Farming Tools Brand Palette -->
    <color name="farming_topbar">#E07854</color>
    <color name="farming_background">#E5E5D8</color>
    <color name="farming_card_surface">#FFFFFF</color>

    <!-- Tool Icon Colors -->
    <color name="icon_fertilizer">#388E3C</color>
    <color name="icon_yield">#1976D2</color>
    <color name="icon_irrigation">#0288D1</color>
    <color name="icon_cost">#E64A19</color>

    <!-- CTA Buttons -->
    <color name="btn_fertilizer">#2E7D32</color>
    <color name="btn_fertilizer_ripple">#1B5E20</color>
    <color name="btn_yield">#1565C0</color>
    <color name="btn_yield_ripple">#0D47A1</color>
    <color name="btn_coming_soon">#4A7C59</color>

    <!-- Text -->
    <color name="text_primary">#212121</color>
    <color name="text_secondary">#757575</color>
    <color name="text_hint">#9E9E9E</color>
    <color name="text_coming_soon_sub">#616161</color>

    <!-- Inputs -->
    <color name="input_border">#BDBDBD</color>
    <color name="topbar_text">#1A1A1A</color>
</resources>
```

### 3.2 `res/values/strings.xml`

```xml
<resources>
    <!-- Hub Screen -->
    <string name="farming_tools_title">Farming Tools / खेती उपकरण</string>

    <!-- Tool Names -->
    <string name="tool_fertilizer_en">Fertilizer Calculator</string>
    <string name="tool_fertilizer_hi">उर्वरक कैलकुलेटर</string>
    <string name="tool_yield_en">Yield Estimator</string>
    <string name="tool_yield_hi">उपज अनुमानक</string>
    <string name="tool_irrigation_en">Irrigation Planner</string>
    <string name="tool_irrigation_hi">सिंचाई योजनाकार</string>
    <string name="tool_cost_en">Cost Calculator</string>
    <string name="tool_cost_hi">लागत कैलकुलेटर</string>

    <!-- Common Inputs -->
    <string name="label_crop_type">Crop Type / फसल का प्रकार</string>
    <string name="hint_select_crop">Select Crop / फसल चुनें</string>
    <string name="label_land_area">Land Area (acres) / भूमि क्षेत्र (एकड़)</string>
    <string name="hint_enter_area">Enter area in acres</string>

    <!-- Buttons -->
    <string name="btn_calculate">Calculate / गणना करें</string>
    <string name="btn_estimate">Estimate / अनुमान लगाएं</string>
    <string name="btn_go_back">Go Back / वापस जाएं</string>

    <!-- Coming Soon -->
    <string name="coming_soon_title">Coming Soon</string>
    <string name="coming_soon_subtitle">This tool is under development / यह उपकरण विकास में है</string>

    <!-- Validation -->
    <string name="error_fill_fields">Please fill all fields / कृपया सभी फ़ील्ड भरें</string>
</resources>
```

### 3.3 `res/values/styles.xml`

```xml
<resources>

    <!-- Global App Theme -->
    <style name="Theme.CropHealth" parent="Theme.Material3.Light.NoActionBar">
        <item name="colorPrimary">@color/btn_fertilizer</item>
        <item name="colorSecondary">@color/btn_yield</item>
        <item name="colorSurface">@color/farming_card_surface</item>
        <item name="android:windowBackground">@color/farming_background</item>
    </style>

    <!-- TopAppBar Title -->
    <style name="TextAppearance.ToolbarTitle" parent="TextAppearance.Material3.TitleLarge">
        <item name="android:textSize">20sp</item>
        <item name="android:textStyle">bold</item>
        <item name="android:textColor">#1A1A1A</item>
    </style>

    <!-- Shared Tool Card -->
    <style name="Widget.App.ToolCard" parent="Widget.Material3.CardView.Elevated">
        <item name="cardCornerRadius">20dp</item>
        <item name="cardElevation">4dp</item>
        <item name="cardBackgroundColor">#FFFFFF</item>
    </style>

    <!-- Input Fields -->
    <style name="Widget.App.TextInputLayout" parent="Widget.Material3.TextInputLayout.OutlinedBox">
        <item name="boxCornerRadiusTopStart">12dp</item>
        <item name="boxCornerRadiusTopEnd">12dp</item>
        <item name="boxCornerRadiusBottomStart">12dp</item>
        <item name="boxCornerRadiusBottomEnd">12dp</item>
        <item name="boxStrokeColor">#BDBDBD</item>
        <item name="hintTextColor">#9E9E9E</item>
    </style>

    <!-- Full-width Pill CTA Button -->
    <style name="Widget.App.Button.Primary" parent="Widget.Material3.Button">
        <item name="android:layout_width">match_parent</item>
        <item name="android:layout_height">52dp</item>
        <item name="cornerRadius">50dp</item>
        <item name="android:textColor">#FFFFFF</item>
        <item name="android:textSize">16sp</item>
        <item name="android:textStyle">bold</item>
    </style>

    <!-- Centered wrap_content Pill Button (Coming Soon only) -->
    <style name="Widget.App.Button.ComingSoon" parent="Widget.Material3.Button">
        <item name="android:layout_width">wrap_content</item>
        <item name="android:layout_height">48dp</item>
        <item name="android:layout_gravity">center_horizontal</item>
        <item name="android:paddingStart">32dp</item>
        <item name="android:paddingEnd">32dp</item>
        <item name="cornerRadius">50dp</item>
        <item name="backgroundTint">#4A7C59</item>
        <item name="android:textColor">#FFFFFF</item>
        <item name="android:textSize">15sp</item>
    </style>

</resources>
```

---

## 4. Navigation Map

```
CropHealthMainActivity
└── FarmingToolsActivity  (hub)
    │
    ├──[Fertilizer card]──► FertilizerCalculatorActivity ──finish()──► hub
    │
    ├──[Yield card]────────► YieldEstimatorActivity ──────finish()──► hub
    │
    ├──[Irrigation card]───► ComingSoonActivity ───────────finish()──► hub
    │
    └──[Cost card]─────────► ComingSoonActivity ───────────finish()──► hub
```

All child activities call `finish()` on back/close. No deep back stack maintained.

---

## 5. Implementation Rules for Agentic AI

### 5.1 Architecture Rules
- Each tool is its own `Activity` — NOT Fragment
- `ComingSoonActivity` is reused for all unimplemented tools
- No `BottomNavigationView` inside Farming Tools — this is a nested feature
- No ViewPager or tabs — tools are independent screens

### 5.2 Visual Rules (STRICT — Do Not Deviate)
- TopAppBar background MUST be `#E07854` — do NOT use Material3 `colorPrimary`
- Screen background MUST be `#E5E5D8` warm beige — do NOT use white or Material3 surface
- Cards MUST use `#FFFFFF` with `20dp` corner radius and `4dp` elevation
- Every user-facing label MUST be bilingual: `"English / हिंदी"` format
- Input fields use `OutlinedBox` style — NOT filled/underlined style
- CTA buttons are pill-shaped (`cornerRadius="50dp"`) and `match_parent` wide
- The Coming Soon "Go Back" button is `wrap_content` wide, centered — NOT full width

### 5.3 Behavior Rules
- Crop dropdown: `AutoCompleteTextView` inside `TextInputLayout` with `ExposedDropdownMenuMode`
- Validation errors: Show `Snackbar` — NOT Toast, NOT AlertDialog
- Calculation results: Expand within the same screen — do NOT open a new Activity
- Coming Soon: Both Irrigation and Cost Calculator screens reuse `ComingSoonActivity`

### 5.4 Localization Rules
- Hindi text is embedded as hardcoded bilingual strings in XML — no separate Hindi locale resource file required
- Format: `"English / हिंदी"` (one space before slash, one space after)
- Font: Do NOT override with custom fonts — system `sans-serif` required for Devanagari rendering

### 5.5 Dependencies

```gradle
// build.gradle (app)
dependencies {
    implementation 'com.google.android.material:material:1.12.0'
    implementation 'androidx.appcompat:appcompat:1.7.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
}
```

---

## 6. Required Vector Assets

| Asset Name | Size | Tint Color | Usage |
|------------|------|-----------|-------|
| `ic_sprout` | 56dp | `#388E3C` | Fertilizer card icon |
| `ic_trending_up` | 56dp | `#1976D2` | Yield card icon |
| `ic_water_drop` | 56dp | `#0288D1` | Irrigation card icon |
| `ic_calculate` | 56dp | `#E64A19` | Cost card icon |
| `ic_arrow_back` | 24dp | `#1A1A1A` | Toolbar back navigation |
| `ic_close` | 24dp | `#757575` | Card close (×) button |
| `ic_construction` | 64dp | — | Coming Soon illustration |

All available from Material Symbols: https://fonts.google.com/icons

---

## 7. Screen Summary Table

| Screen | Activity Class | Layout File | State |
|--------|---------------|-------------|-------|
| Farming Tools Hub | `FarmingToolsActivity` | `activity_farming_tools.xml` | Implement |
| Fertilizer Calculator | `FertilizerCalculatorActivity` | `activity_fertilizer_calculator.xml` | Implement |
| Yield Estimator | `YieldEstimatorActivity` | `activity_yield_estimator.xml` | Implement |
| Irrigation Planner | `ComingSoonActivity` | `activity_coming_soon.xml` | Coming Soon |
| Cost Calculator | `ComingSoonActivity` | `activity_coming_soon.xml` | Coming Soon |
