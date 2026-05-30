package com.example.backend;

import lombok.Getter;

public class ImagingSatelliteParam extends SatelliteParam {
    @Getter
    private final double resolution;

    ImagingSatelliteParam() {
        super(SatelliteType.IMAGE, null, 0.);
        this.resolution = 0.;
    }

    ImagingSatelliteParam(String name, double batteryLevel, double resolution) {
        super(SatelliteType.IMAGE, name, batteryLevel);
        this.resolution = resolution;
    }
}
