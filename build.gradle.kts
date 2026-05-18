buildscript {
    repositories {
        mavenLocal()
        maven("https://maven.aliyun.com/repository/public")
        maven("https://maven.aliyun.com/repository/gradle-plugin")
        gradlePluginPortal()
    }
}

allprojects {
    group = "com.github.k-1ng"
    version = "1.0.0"

    repositories {
        mavenLocal()
        maven("https://maven.aliyun.com/repository/public")
        mavenCentral()
    }

    plugins.withType<JavaPlugin> {
        configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(25))
            }
        }

        configurations {
            named("annotationProcessor") {
                description = "Dependencies for annotation processors"
            }
        }

        dependencies {
            add("implementation", platform(libs.mybatis.flex.dependencies))
            add("implementation", platform(libs.spring.boot.dependencies))

            add("compileOnly", libs.jspecify)

            add("annotationProcessor", libs.lombok)
            add("annotationProcessor", libs.mapstruct.processor)

            add("testImplementation", libs.junit.jupiter)
            add("testRuntimeOnly", libs.junit.platform.launcher)
        }

        tasks.withType<JavaCompile> {
            options.encoding = "UTF-8"
            options.compilerArgs.add("-parameters")
            options.annotationProcessorPath = configurations.getByName("annotationProcessor")
        }

        tasks.withType<Test> {
            useJUnitPlatform()
        }
    }
}
