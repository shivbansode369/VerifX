package in.vish.VerifX.service;

import in.vish.VerifX.io.ProfileRequest;
import in.vish.VerifX.io.ProfileResponse;

public interface ProfileService {

    ProfileResponse createProfile(ProfileRequest request);
    ProfileResponse getProfile(String email);
}
