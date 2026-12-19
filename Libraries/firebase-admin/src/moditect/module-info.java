// SPDX-License-Identifier: Apache-2.0
open module firebase.admin {
    // Native-image adapters use these shaded Netty types in their signatures.
    exports com.google.firebase.internal.shaded.io.grpc.netty.shaded.io.netty.buffer;
    exports com.google.firebase.internal.shaded.io.grpc.netty.shaded.io.netty.util.internal.logging;

    uses com.google.firebase.internal.shaded.io.opentelemetry.context.ContextStorageProvider;
    uses com.google.cloud.grpc.GrpcTransportOptions$ExecutorFactory;
    uses com.google.cloud.firestore.FirestoreFactory;
    uses com.google.cloud.firestore.FirestoreRpcFactory;
    uses com.google.firebase.internal.shaded.org.slf4j.spi.SLF4JServiceProvider;

    requires java.logging;
    requires java.net.http;
    requires java.management;
    requires java.naming;
    requires java.sql;
    requires java.xml;
    requires java.security.jgss;
    requires jdk.unsupported;

    exports android.annotation;
    exports com.ctc.wstx.api;
    exports com.ctc.wstx.cfg;
    exports com.ctc.wstx.dom;
    exports com.ctc.wstx.dtd;
    exports com.ctc.wstx.ent;
    exports com.ctc.wstx.evt;
    exports com.ctc.wstx.exc;
    exports com.ctc.wstx.io;
    exports com.ctc.wstx.osgi;
    exports com.ctc.wstx.sax;
    exports com.ctc.wstx.sr;
    exports com.ctc.wstx.stax;
    exports com.ctc.wstx.sw;
    exports com.ctc.wstx.util;
    exports com.google.api;
    exports com.google.api.client.auth.oauth;
    exports com.google.api.client.auth.oauth2;
    exports com.google.api.client.auth.openidconnect;
    exports com.google.api.client.extensions.appengine.datastore;
    exports com.google.api.client.extensions.appengine.http;
    exports com.google.api.client.googleapis;
    exports com.google.api.client.googleapis.apache.v2;
    exports com.google.api.client.googleapis.auth.oauth2;
    exports com.google.api.client.googleapis.batch;
    exports com.google.api.client.googleapis.batch.json;
    exports com.google.api.client.googleapis.compute;
    exports com.google.api.client.googleapis.javanet;
    exports com.google.api.client.googleapis.json;
    exports com.google.api.client.googleapis.media;
    exports com.google.api.client.googleapis.mtls;
    exports com.google.api.client.googleapis.notifications;
    exports com.google.api.client.googleapis.notifications.json;
    exports com.google.api.client.googleapis.notifications.json.gson;
    exports com.google.api.client.googleapis.services;
    exports com.google.api.client.googleapis.services.json;
    exports com.google.api.client.googleapis.testing;
    exports com.google.api.client.googleapis.testing.auth.oauth2;
    exports com.google.api.client.googleapis.testing.compute;
    exports com.google.api.client.googleapis.testing.json;
    exports com.google.api.client.googleapis.testing.notifications;
    exports com.google.api.client.googleapis.testing.services;
    exports com.google.api.client.googleapis.testing.services.json;
    exports com.google.api.client.googleapis.util;
    exports com.google.api.client.http;
    exports com.google.api.client.http.apache;
    exports com.google.api.client.http.apache.v2;
    exports com.google.api.client.http.javanet;
    exports com.google.api.client.http.json;
    exports com.google.api.client.json;
    exports com.google.api.client.json.gson;
    exports com.google.api.client.json.jackson2;
    exports com.google.api.client.json.rpc2;
    exports com.google.api.client.json.webtoken;
    exports com.google.api.client.testing.http;
    exports com.google.api.client.testing.http.apache;
    exports com.google.api.client.testing.http.javanet;
    exports com.google.api.client.testing.json;
    exports com.google.api.client.testing.json.webtoken;
    exports com.google.api.client.testing.util;
    exports com.google.api.client.util;
    exports com.google.api.client.util.escape;
    exports com.google.api.client.util.store;
    exports com.google.api.core;
    exports com.google.api.gax.batching;
    exports com.google.api.gax.core;
    exports com.google.api.gax.grpc;
    exports com.google.api.gax.grpc.nativeimage;
    exports com.google.api.gax.httpjson;
    exports com.google.api.gax.httpjson.longrunning;
    exports com.google.api.gax.httpjson.longrunning.stub;
    exports com.google.api.gax.logging;
    exports com.google.api.gax.longrunning;
    exports com.google.api.gax.nativeimage;
    exports com.google.api.gax.paging;
    exports com.google.api.gax.resumable;
    exports com.google.api.gax.retrying;
    exports com.google.api.gax.rpc;
    exports com.google.api.gax.rpc.internal;
    exports com.google.api.gax.rpc.mtls;
    exports com.google.api.gax.tracing;
    exports com.google.api.gax.util;
    exports com.google.api.pathtemplate;
    exports com.google.api.resourcenames;
    exports com.google.api.services.storage;
    exports com.google.api.services.storage.model;
    exports com.google.apps.card.v1;
    exports com.google.auth;
    exports com.google.auth.http;
    exports com.google.auth.mtls;
    exports com.google.auth.oauth2;
    exports com.google.auto.value;
    exports com.google.auto.value.extension.memoized;
    exports com.google.auto.value.extension.serializable;
    exports com.google.auto.value.extension.toprettystring;
    exports com.google.cloud;
    exports com.google.cloud.audit;
    exports com.google.cloud.firestore;
    exports com.google.cloud.firestore.annotation;
    exports com.google.cloud.firestore.collection;
    exports com.google.cloud.firestore.encoding;
    exports com.google.cloud.firestore.pipeline.expressions;
    exports com.google.cloud.firestore.pipeline.stages;
    exports com.google.cloud.firestore.spi.v1;
    exports com.google.cloud.firestore.telemetry;
    exports com.google.cloud.firestore.v1;
    exports com.google.cloud.firestore.v1.stub;
    exports com.google.cloud.grpc;
    exports com.google.cloud.http;
    exports com.google.cloud.location;
    exports com.google.cloud.monitoring.v3;
    exports com.google.cloud.monitoring.v3.stub;
    exports com.google.cloud.opentelemetry.detection;
    exports com.google.cloud.opentelemetry.metric;
    exports com.google.cloud.opentelemetry.resource;
    exports com.google.cloud.opentelemetry.shadow.semconv;
    exports com.google.cloud.spi;
    exports com.google.cloud.storage;
    exports com.google.cloud.storage.multipartupload.model;
    exports com.google.cloud.storage.spi;
    exports com.google.cloud.storage.spi.v1;
    exports com.google.cloud.storage.testing;
    exports com.google.cloud.storage.transfermanager;
    exports com.google.cloud.testing;
    exports com.google.firebase;
    exports com.google.firebase.appcheck;
    exports com.google.firebase.appcheck.internal;
    exports com.google.firebase.auth;
    exports com.google.firebase.auth.hash;
    exports com.google.firebase.auth.internal;
    exports com.google.firebase.auth.multitenancy;
    exports com.google.firebase.cloud;
    exports com.google.firebase.database;
    exports com.google.firebase.database.annotations;
    exports com.google.firebase.database.collection;
    exports com.google.firebase.database.connection;
    exports com.google.firebase.database.connection.util;
    exports com.google.firebase.database.core;
    exports com.google.firebase.database.core.operation;
    exports com.google.firebase.database.core.persistence;
    exports com.google.firebase.database.core.utilities;
    exports com.google.firebase.database.core.view;
    exports com.google.firebase.database.core.view.filter;
    exports com.google.firebase.database.snapshot;
    exports com.google.firebase.database.util;
    exports com.google.firebase.database.utilities;
    exports com.google.firebase.database.utilities.encoding;
    exports com.google.firebase.iid;
    exports com.google.firebase.internal;
    exports com.google.firebase.messaging;
    exports com.google.firebase.messaging.internal;
    exports com.google.firebase.phonenumberverification;
    exports com.google.firebase.phonenumberverification.internal;
    exports com.google.firebase.projectmanagement;
    exports com.google.firebase.remoteconfig;
    exports com.google.firebase.remoteconfig.internal;
    exports com.google.firestore.bundle;
    exports com.google.firestore.v1;
    exports com.google.geo.type;
    exports com.google.iam.v1;
    exports com.google.iam.v1.logging;
    exports com.google.logging.type;
    exports com.google.longrunning;
    exports com.google.longrunning.stub;
    exports com.google.monitoring.v3;
    exports com.google.protobuf;
    exports com.google.protobuf.compiler;
    exports com.google.protobuf.util;
    exports com.google.rpc;
    exports com.google.rpc.context;
    exports com.google.shopping.type;
    exports com.google.storage.v2;
    exports com.google.storage.v2.stub;
    exports com.google.type;
    exports com.nimbusds.jose;
    exports com.nimbusds.jose.crypto;
    exports com.nimbusds.jose.crypto.bc;
    exports com.nimbusds.jose.crypto.factories;
    exports com.nimbusds.jose.crypto.impl;
    exports com.nimbusds.jose.crypto.opts;
    exports com.nimbusds.jose.crypto.utils;
    exports com.nimbusds.jose.jca;
    exports com.nimbusds.jose.jwk;
    exports com.nimbusds.jose.jwk.gen;
    exports com.nimbusds.jose.jwk.source;
    exports com.nimbusds.jose.mint;
    exports com.nimbusds.jose.proc;
    exports com.nimbusds.jose.produce;
    exports com.nimbusds.jose.shaded.gson;
    exports com.nimbusds.jose.shaded.gson.annotations;
    exports com.nimbusds.jose.shaded.gson.internal;
    exports com.nimbusds.jose.shaded.gson.internal.bind;
    exports com.nimbusds.jose.shaded.gson.internal.bind.util;
    exports com.nimbusds.jose.shaded.gson.internal.reflect;
    exports com.nimbusds.jose.shaded.gson.internal.sql;
    exports com.nimbusds.jose.shaded.gson.reflect;
    exports com.nimbusds.jose.shaded.gson.stream;
    exports com.nimbusds.jose.shaded.jcip;
    exports com.nimbusds.jose.util;
    exports com.nimbusds.jose.util.cache;
    exports com.nimbusds.jose.util.events;
    exports com.nimbusds.jose.util.health;
    exports com.nimbusds.jwt;
    exports com.nimbusds.jwt.proc;
    exports com.nimbusds.jwt.util;
    exports dev.cel.common;
    exports dev.cel.common.annotations;
    exports dev.cel.common.ast;
    exports dev.cel.common.exceptions;
    exports dev.cel.common.internal;
    exports dev.cel.common.types;
    exports dev.cel.common.values;
    exports dev.cel.expr;
    exports dev.cel.runtime;
    exports dev.cel.runtime.planner;
    exports dev.cel.runtime.standard;

    uses com.google.firebase.internal.shaded.com.fasterxml.jackson.core.JsonFactory;

    provides com.google.firebase.internal.shaded.com.fasterxml.jackson.core.JsonFactory with
            com.google.firebase.internal.shaded.com.fasterxml.jackson.core.JsonFactory,
            com.google.firebase.internal.shaded.com.fasterxml.jackson.dataformat.xml.XmlFactory;

    uses com.google.firebase.internal.shaded.com.fasterxml.jackson.core.ObjectCodec;

    provides com.google.firebase.internal.shaded.com.fasterxml.jackson.core.ObjectCodec with
            com.google.firebase.internal.shaded.com.fasterxml.jackson.databind.ObjectMapper,
            com.google.firebase.internal.shaded.com.fasterxml.jackson.dataformat.xml.XmlMapper;

    uses com.google.firebase.internal.shaded.com.fasterxml.jackson.databind.Module;

    provides com.google.firebase.internal.shaded.com.fasterxml.jackson.databind.Module with
            com.google.firebase.internal.shaded.com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

    uses com.google.firebase.internal.shaded.io.grpc.LoadBalancerProvider;

    provides com.google.firebase.internal.shaded.io.grpc.LoadBalancerProvider with
            com.google.firebase.internal.shaded.io.grpc.grpclb.GrpclbLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.internal.PickFirstLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.protobuf.services.internal
                    .HealthCheckingRoundRobinLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.rls.RlsLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.util.OutlierDetectionLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.util.RandomSubsettingLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider,
            com.google.firebase.internal.shaded.io.grpc.xds.CdsLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.ClusterImplLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.ClusterManagerLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.LeastRequestLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.PriorityLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.RingHashLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.WeightedRoundRobinLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.WeightedTargetLoadBalancerProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.WrrLocalityLoadBalancerProvider;

    uses com.google.firebase.internal.shaded.io.grpc.ManagedChannelProvider;

    provides com.google.firebase.internal.shaded.io.grpc.ManagedChannelProvider with
            com.google.firebase.internal.shaded.io.grpc.netty.shaded.io.grpc.netty.NettyChannelProvider,
            com.google.firebase.internal.shaded.io.grpc.netty.shaded.io.grpc.netty.UdsNettyChannelProvider;

    uses com.google.firebase.internal.shaded.io.grpc.NameResolverProvider;

    provides com.google.firebase.internal.shaded.io.grpc.NameResolverProvider with
            com.google.firebase.internal.shaded.io.grpc.googleapis.GoogleCloudToProdExperimentalNameResolverProvider,
            com.google.firebase.internal.shaded.io.grpc.googleapis.GoogleCloudToProdNameResolverProvider,
            com.google.firebase.internal.shaded.io.grpc.grpclb.SecretGrpclbNameResolverProvider$Provider,
            com.google.firebase.internal.shaded.io.grpc.internal.DnsNameResolverProvider,
            com.google.firebase.internal.shaded.io.grpc.netty.shaded.io.grpc.netty.UdsNameResolverProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.XdsNameResolverProvider;

    uses com.google.firebase.internal.shaded.io.grpc.ServerProvider;

    provides com.google.firebase.internal.shaded.io.grpc.ServerProvider with
            com.google.firebase.internal.shaded.io.grpc.netty.shaded.io.grpc.netty.NettyServerProvider;

    uses com.google.firebase.internal.shaded.io.grpc.xds.XdsCredentialsProvider;

    provides com.google.firebase.internal.shaded.io.grpc.xds.XdsCredentialsProvider with
            com.google.firebase.internal.shaded.io.grpc.xds.internal.GoogleDefaultXdsCredentialsProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.internal.InsecureXdsCredentialsProvider,
            com.google.firebase.internal.shaded.io.grpc.xds.internal.TlsXdsCredentialsProvider;

    uses com.google.firebase.internal.shaded.io.opentelemetry.sdk.autoconfigure.spi.ResourceProvider;

    provides com.google.firebase.internal.shaded.io.opentelemetry.sdk.autoconfigure.spi.ResourceProvider with
            com.google.firebase.internal.shaded.io.opentelemetry.contrib.gcp.resource.GCPResourceProvider;

    uses com.google.firebase.internal.shaded.org.codehaus.stax2.validation.XMLValidationSchemaFactory;

    provides com.google.firebase.internal.shaded.org.codehaus.stax2.validation.XMLValidationSchemaFactory with
            com.ctc.wstx.dtd.DTDSchemaFactory;

    uses com.google.firebase.internal.shaded.org.threeten.bp.zone.ZoneRulesProvider;

    provides com.google.firebase.internal.shaded.org.threeten.bp.zone.ZoneRulesProvider with
            com.google.firebase.internal.shaded.org.threeten.bp.zone.TzdbZoneRulesProvider;

    uses java.time.chrono.Chronology;

    provides java.time.chrono.Chronology with
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.BritishCutoverChronology,
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.CopticChronology,
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.DiscordianChronology,
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.EthiopicChronology,
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.InternationalFixedChronology,
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.JulianChronology,
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.PaxChronology,
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.Symmetry010Chronology,
            com.google.firebase.internal.shaded.org.threeten.extra.chrono.Symmetry454Chronology;

    uses javax.xml.stream.XMLEventFactory;

    provides javax.xml.stream.XMLEventFactory with
            com.ctc.wstx.stax.WstxEventFactory;

    uses javax.xml.stream.XMLInputFactory;

    provides javax.xml.stream.XMLInputFactory with
            com.ctc.wstx.stax.WstxInputFactory;

    uses javax.xml.stream.XMLOutputFactory;

    provides javax.xml.stream.XMLOutputFactory with
            com.ctc.wstx.stax.WstxOutputFactory;
}
