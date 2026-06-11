# Widget / Component List (with properties)

This document lists the Android UI components/widgets used in the **FoodAdmin** admin
panel, with 3–5 key properties used for each. (Requirement: at least 50 components.)

> Legend: properties are shown with the `android:` / `app:` attribute names actually used.

## Layouts & Containers

1. **DrawerLayout** — `id`, `layout_width`, `layout_height`, `fitsSystemWindows`
2. **LinearLayout** — `orientation`, `weightSum`, `layout_weight`, `gravity`, `padding`
3. **RelativeLayout** — `layout_alignParentTop`, `layout_centerInParent`, `layout_below`, `background`
4. **FrameLayout** — `id`, `layout_width`, `layout_height`, `layout_weight`
5. **ScrollView** — `fillViewport`, `layout_width`, `layout_height`, `background`
6. **NestedScrollView** — `fillViewport`, `background`, `layout_width`, `layout_height`
7. **HorizontalScrollView** — `scrollbars`, `background`, `paddingStart`, `paddingEnd`
8. **CardView** (androidx.cardview) — `cardCornerRadius`, `cardElevation`, `cardBackgroundColor`, `layout_margin`
9. **MaterialCardView (style CardMetric)** — `cardCornerRadius`, `cardElevation`, `layout_weight`
10. **AppBarLayout** — `theme`, `layout_width`, `layout_height`
11. **SwipeRefreshLayout** — `id`, `layout_width`, `layout_height`, `layout_weight`

## Text & Labels

12. **TextView** — `text`, `textColor`, `textSize`, `textStyle`, `gravity`
13. **TextClock** — `format12Hour`, `textColor`, `textSize`, `id`
14. **RatingBar** — `numStars`, `rating`, `isIndicator`, `progressTint`, `style`

## Inputs

15. **EditText** — `hint`, `inputType`, `maxLines`, `background`, `textColorHint`
16. **TextInputLayout** — `hint`, `startIconDrawable`, `boxStrokeColor`, `passwordToggleEnabled`, `style`
17. **TextInputEditText** — `inputType`, `maxLines`, `layout_width`, `id`
18. **CheckBox** — `text`, `buttonTint`, `textColor`, `id`
19. **SwitchMaterial** — `text`, `checked`, `thumbTint`, `textColor`, `id`
20. **Spinner** — `background`, `padding`, `layout_width`, `id`
21. **SeekBar** — `max`, `progress`, `progressTint`, `thumbTint`, `id`
22. **RadioGroup** — `orientation`, `id`, `layout_width`, `layout_height`
23. **RadioButton** — `text`, `checked`, `buttonTint`, `layout_marginStart`, `id`
24. **AutoComplete (Spinner dropdown item)** — `simple_spinner_dropdown_item` layout

## Buttons

25. **MaterialButton** — `text`, `backgroundTint`, `cornerRadius`, `icon`, `iconGravity`
26. **MaterialButton (Outlined)** — `strokeColor`, `textColor`, `iconTint`, `cornerRadius`, `style`
27. **MaterialButton (TextButton)** — `text`, `textColor`, `style`
28. **Button** (framework) — `text`, `textColor`, `textSize`, `padding`, `style`
29. **ImageButton** — `src`, `background`, `contentDescription`, `layout_width`
30. **FloatingActionButton** — `src`, `backgroundTint`, `tint`, `contentDescription`, `layout_gravity`

## Images & Icons

31. **ImageView** — `src`, `background`, `padding`, `contentDescription`, `tint`
32. **VectorDrawable** (e.g. `ic_dashboard`) — `width`, `height`, `viewportWidth`, `tint`, `pathData`

## Progress & Dividers

33. **ProgressBar (indeterminate)** — `visibility`, `layout_gravity`, `id`
34. **ProgressBar (horizontal)** — `max`, `progress`, `progressTint`, `style`
35. **View (divider / chart bar)** — `layout_height`, `background`, `layout_weight`, `layout_margin`

## Navigation

36. **NavigationView** — `headerLayout`, `menu`, `layout_gravity`, `background`, `fitsSystemWindows`
37. **MaterialToolbar** — `title`, `titleTextColor`, `background`, `layout_height`
38. **BottomNavigationView** — `menu`, `itemIconTint`, `itemTextColor`, `labelVisibilityMode`, `background`
39. **TabLayout** — `tabIndicatorColor`, `tabSelectedTextColor`, `tabTextColor`, `background`
40. **TabItem** — `text`, `layout_width`, `layout_height`
41. **Menu** (resource) — `id`, `icon`, `title`, `checkableBehavior`
42. **MenuItem** — `id`, `icon`, `title`, `showAsAction`

## Lists

43. **RecyclerView** — `layout_width`, `layout_height`, `clipToPadding`, `paddingBottom`, `id`
44. **RecyclerView.Adapter** — `onCreateViewHolder`, `onBindViewHolder`, `getItemCount`
45. **RecyclerView.ViewHolder** — holds `TextView`, `ImageButton`, `SwitchMaterial` refs
46. **LinearLayoutManager** — vertical list orientation for RecyclerViews

## Chips

47. **ChipGroup** — `singleLine`, `singleSelection`, `id`, `layout_width`
48. **Chip (Choice style)** — `text`, `checked`, `style`, `id`

## Feedback / Dialogs

49. **AlertDialog** — `title`, `message`, `icon`, `positiveButton`, `negativeButton`
50. **Toast** — `text`, `duration` (`makeText`, `show`)
51. **Snackbar** — `text`, `duration`, `setAction` (UNDO), `make`

## Adapters & Helpers

52. **ArrayAdapter** — backing data, `simple_spinner_dropdown_item`, attached to Spinner
53. **ActionBarDrawerToggle** — links Toolbar + DrawerLayout, `syncState`, open/close strings
54. **Fragment** — `onCreateView`, `inflate`, lifecycle host for each screen
55. **AppCompatActivity** — `setContentView`, `setSupportActionBar`, `onCreateOptionsMenu`

## Drawable Resources

56. **Shape Drawable – oval** (`bg_icon_circle`, `bg_avatar`) — `shape`, `solid`, `stroke`
57. **Shape Drawable – rectangle** (`bg_rounded_field`, `bg_status_pill`) — `corners`, `solid`, `stroke`
58. **GradientDrawable** (`bg_header_gradient`, `bg_drawer_header`) — `gradient`, `angle`, `startColor`, `endColor`
59. **RippleDrawable** (`?attr/selectableItemBackgroundBorderless`) — touch feedback on ImageButtons

> Total distinct components/widgets documented: **59** (exceeds the required 50).
