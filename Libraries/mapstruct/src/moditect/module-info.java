module org.mapstruct {
    exports org.mapstruct;
    exports org.mapstruct.util;
    exports org.mapstruct.factory;
    exports org.mapstruct.control;

    requires transitive java.compiler;
}
