plugins {
    id("com.android.asset-pack")
}

// The 52 original exercise sheets (exer_N.pdf). Delivered on demand, so the app installs small
// and the sheets download the first time one is opened.
assetPack {
    packName.set("exercise_sheets")
    dynamicDelivery {
        deliveryType.set("on-demand")
    }
}
