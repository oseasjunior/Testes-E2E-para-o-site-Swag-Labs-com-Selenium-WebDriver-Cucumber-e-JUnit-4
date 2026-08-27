package com.oseas.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/com/oseas/features", // caminho dos arquivos .feature
        glue = { "com.oseas.steps", "com.oseas.hooks" }, // pacote onde estão os Steps
        plugin = { "pretty", "html:target/cucumber-report.html" }, // relatórios
        monochrome = true // saída mais legível no console
)
public class TestRunner {

}
