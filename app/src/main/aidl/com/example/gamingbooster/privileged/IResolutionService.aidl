package com.example.gamingbooster.privileged;

interface IResolutionService {
    String readDisplaySize() = 1;
    String setDisplaySize(int width, int height) = 2;
    String resetDisplaySize(boolean hadOverride, int originalWidth, int originalHeight) = 3;
    void destroy() = 16777114;
}
