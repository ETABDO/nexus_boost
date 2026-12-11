package com.example.gamingbooster.privileged;

interface IResolutionService {
    String setGameScale(String packageName, int percent) = 1;
    String resetGameScale(String packageName) = 2;
    void destroy() = 16777114;
}
