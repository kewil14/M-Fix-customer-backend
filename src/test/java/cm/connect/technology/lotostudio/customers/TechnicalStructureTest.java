package cm.connect.technology.lotostudio.customers;

import static com.tngtech.archunit.base.DescribedPredicate.alwaysTrue;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.belongToAnyOf;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packagesOf = MfixServiceCustomersApplication.class, importOptions = DoNotIncludeTests.class)
class TechnicalStructureTest {

    // prettier-ignore
    @ArchTest
    static final ArchRule respectsTechnicalArchitectureLayers = layeredArchitecture()
    .consideringAllDependencies()
        .layer("Config").definedBy("..config..")
        .layer("Feignclients").definedBy("..feignclients..")
        .layer("Init").definedBy("..init..")
        .layer("Web").definedBy("..web..")
        .optionalLayer("Service").definedBy("..service..")
        .layer("Securities").definedBy("..securities..")
        .layer("Repositories").definedBy("..repositories..")
        .layer("Entities").definedBy("..entities..")


        .ignoreDependency(belongToAnyOf(MfixServiceCustomersApplication.class), alwaysTrue())
        .ignoreDependency(alwaysTrue(), belongToAnyOf(
            cm.connect.technology.lotostudio.customers.enums.Constants.class
        ));
}
