package com.campushub.patterns.creational.abstractfactory;

import com.campushub.domain.ResourceFamily;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ResourceFactoriesTest {

    @Test
    void onlineFactoryCreatesOnlineVenueAttendanceAndMaterials() {
        var family = new OnlineResourceFactory().createFamily();

        assertThat(family.venue().label()).isEqualTo("Virtual meeting room");
        assertThat(family.attendance().label()).isEqualTo("Online check-in");
        assertThat(family.materials().label()).isEqualTo("Digital materials");
    }

    @Test
    void physicalFactoryCreatesPhysicalVenueAttendanceAndMaterials() {
        var family = new PhysicalResourceFactory().createFamily();

        assertThat(family.venue().label()).isEqualTo("Campus room");
        assertThat(family.attendance().label()).isEqualTo("On-site check-in desk");
        assertThat(family.materials().label()).isEqualTo("Printed welcome pack");
    }

    @Test
    void familyWithMixedFormatsIsRejected() {
        var online = new OnlineResourceFactory();
        var physical = new PhysicalResourceFactory();

        assertThatThrownBy(() -> new ResourceFamily(
                online.createVenue(), physical.createAttendance(), online.createMaterials()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}