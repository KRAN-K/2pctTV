package com.google.crypto.tink.jwt;

import defpackage.bz1;
import defpackage.cd2;
import defpackage.ez1;
import defpackage.hz1;
import defpackage.ky1;
import defpackage.u32;
import defpackage.ux1;
import defpackage.xy1;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class RawJwt {
    private static final long MAX_TIMESTAMP_VALUE = 253402300799L;
    private final bz1 payload;
    private final Optional<String> typeHeader;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Builder {
        private final bz1 payload;
        private Optional<String> typeHeader;
        private boolean withoutExpiration;

        private void setTimestampClaim(String str, Instant instant) {
            long epochSecond = instant.getEpochSecond();
            if (epochSecond > RawJwt.MAX_TIMESTAMP_VALUE || epochSecond < 0) {
                throw new IllegalArgumentException(cd2.p("timestamp of claim ", str, " is out of range"));
            }
            this.payload.m(str, new hz1(Long.valueOf(epochSecond)));
        }

        public Builder addAudience(String str) {
            ux1 ux1Var;
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException("invalid string");
            }
            if (this.payload.R.containsKey("aud")) {
                ky1 ky1VarQ = this.payload.q("aud");
                ky1VarQ.getClass();
                if (!(ky1VarQ instanceof ux1)) {
                    throw new IllegalArgumentException("addAudience can't be used together with setAudience");
                }
                ux1Var = ky1VarQ.g();
            } else {
                ux1Var = new ux1();
            }
            ux1Var.n(str);
            this.payload.m("aud", ux1Var);
            return this;
        }

        public Builder addBooleanClaim(String str, boolean z) {
            JwtNames.validate(str);
            this.payload.m(str, new hz1(Boolean.valueOf(z)));
            return this;
        }

        public Builder addJsonArrayClaim(String str, String str2) throws JwtInvalidException {
            JwtNames.validate(str);
            this.payload.m(str, JsonUtil.parseJsonArray(str2));
            return this;
        }

        public Builder addJsonObjectClaim(String str, String str2) throws JwtInvalidException {
            JwtNames.validate(str);
            this.payload.m(str, JsonUtil.parseJson(str2));
            return this;
        }

        public Builder addNullClaim(String str) {
            JwtNames.validate(str);
            this.payload.m(str, xy1.R);
            return this;
        }

        public Builder addNumberClaim(String str, double d) {
            JwtNames.validate(str);
            this.payload.m(str, new hz1(Double.valueOf(d)));
            return this;
        }

        public Builder addStringClaim(String str, String str2) {
            if (!JsonUtil.isValidString(str2)) {
                throw new IllegalArgumentException();
            }
            JwtNames.validate(str);
            this.payload.m(str, new hz1(str2));
            return this;
        }

        public RawJwt build() {
            return new RawJwt(this);
        }

        public Builder setAudience(String str) {
            if (this.payload.R.containsKey("aud")) {
                ky1 ky1VarQ = this.payload.q("aud");
                ky1VarQ.getClass();
                if (ky1VarQ instanceof ux1) {
                    throw new IllegalArgumentException("setAudience can't be used together with setAudiences or addAudience");
                }
            }
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException("invalid string");
            }
            this.payload.m("aud", new hz1(str));
            return this;
        }

        public Builder setAudiences(List<String> list) {
            if (this.payload.R.containsKey("aud")) {
                ky1 ky1VarQ = this.payload.q("aud");
                ky1VarQ.getClass();
                if (!(ky1VarQ instanceof ux1)) {
                    throw new IllegalArgumentException("setAudiences can't be used together with setAudience");
                }
            }
            if (list.isEmpty()) {
                throw new IllegalArgumentException("audiences must not be empty");
            }
            ux1 ux1Var = new ux1();
            for (String str : list) {
                if (!JsonUtil.isValidString(str)) {
                    throw new IllegalArgumentException("invalid string");
                }
                ux1Var.n(str);
            }
            this.payload.m("aud", ux1Var);
            return this;
        }

        public Builder setExpiration(Instant instant) {
            setTimestampClaim("exp", instant);
            return this;
        }

        public Builder setIssuedAt(Instant instant) {
            setTimestampClaim("iat", instant);
            return this;
        }

        public Builder setIssuer(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("iss", new hz1(str));
            return this;
        }

        public Builder setJwtId(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("jti", new hz1(str));
            return this;
        }

        public Builder setNotBefore(Instant instant) {
            setTimestampClaim("nbf", instant);
            return this;
        }

        public Builder setSubject(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("sub", new hz1(str));
            return this;
        }

        public Builder setTypeHeader(String str) {
            this.typeHeader = Optional.of(str);
            return this;
        }

        public Builder withoutExpiration() {
            this.withoutExpiration = true;
            return this;
        }

        private Builder() {
            this.typeHeader = Optional.empty();
            this.withoutExpiration = false;
            this.payload = new bz1();
        }
    }

    public static RawJwt fromJsonPayload(Optional<String> optional, String str) throws JwtInvalidException {
        return new RawJwt(optional, str);
    }

    private Instant getInstant(String str) throws JwtInvalidException {
        if (!this.payload.R.containsKey(str)) {
            throw new JwtInvalidException(cd2.p("claim ", str, " does not exist"));
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        if (!(ky1VarQ instanceof hz1) || !(this.payload.q(str).i().R instanceof Number)) {
            throw new JwtInvalidException(cd2.p("claim ", str, " is not a timestamp"));
        }
        try {
            return Instant.ofEpochMilli((long) (this.payload.q(str).i().f() * 1000.0d));
        } catch (NumberFormatException e) {
            throw new JwtInvalidException("claim " + str + " is not a timestamp: " + e);
        }
    }

    private String getStringClaimInternal(String str) throws JwtInvalidException {
        if (!this.payload.R.containsKey(str)) {
            throw new JwtInvalidException(cd2.p("claim ", str, " does not exist"));
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        if ((ky1VarQ instanceof hz1) && (this.payload.q(str).i().R instanceof String)) {
            return this.payload.q(str).l();
        }
        throw new JwtInvalidException(cd2.p("claim ", str, " is not a string"));
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    private void validateAudienceClaim() throws JwtInvalidException {
        if (this.payload.R.containsKey("aud")) {
            ky1 ky1VarQ = this.payload.q("aud");
            ky1VarQ.getClass();
            if (!((ky1VarQ instanceof hz1) && (this.payload.q("aud").i().R instanceof String)) && getAudiences().size() < 1) {
                throw new JwtInvalidException("invalid JWT payload: claim aud is present but empty.");
            }
        }
    }

    private void validateStringClaim(String str) throws JwtInvalidException {
        if (this.payload.R.containsKey(str)) {
            ky1 ky1VarQ = this.payload.q(str);
            ky1VarQ.getClass();
            if (!(ky1VarQ instanceof hz1) || !(this.payload.q(str).i().R instanceof String)) {
                throw new JwtInvalidException(cd2.p("invalid JWT payload: claim ", str, " is not a string."));
            }
        }
    }

    private void validateTimestampClaim(String str) throws JwtInvalidException {
        if (this.payload.R.containsKey(str)) {
            ky1 ky1VarQ = this.payload.q(str);
            ky1VarQ.getClass();
            if (!(ky1VarQ instanceof hz1) || !(this.payload.q(str).i().R instanceof Number)) {
                throw new JwtInvalidException(cd2.p("invalid JWT payload: claim ", str, " is not a number."));
            }
            double dF = this.payload.q(str).i().f();
            if (dF > 2.53402300799E11d || dF < 0.0d) {
                throw new JwtInvalidException(cd2.p("invalid JWT payload: claim ", str, " has an invalid timestamp"));
            }
        }
    }

    public Set<String> customClaimNames() {
        HashSet hashSet = new HashSet();
        for (String str : (u32) this.payload.R.keySet()) {
            if (!JwtNames.isRegisteredName(str)) {
                hashSet.add(str);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public List<String> getAudiences() throws JwtInvalidException {
        if (!hasAudiences()) {
            throw new JwtInvalidException("claim aud does not exist");
        }
        ky1 ky1VarQ = this.payload.q("aud");
        ky1VarQ.getClass();
        if (ky1VarQ instanceof hz1) {
            if (ky1VarQ.i().R instanceof String) {
                return Collections.unmodifiableList(Arrays.asList(ky1VarQ.l()));
            }
            throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", ky1VarQ));
        }
        if (!(ky1VarQ instanceof ux1)) {
            throw new JwtInvalidException("claim aud is not a string or a JSON array");
        }
        ux1 ux1VarG = ky1VarQ.g();
        ArrayList arrayList = ux1VarG.R;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ky1 ky1VarO = ux1VarG.o(i);
            ky1VarO.getClass();
            if (!(ky1VarO instanceof hz1) || !(ux1VarG.o(i).i().R instanceof String)) {
                throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", ux1VarG.o(i)));
            }
            arrayList2.add(ux1VarG.o(i).l());
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public Boolean getBooleanClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            throw new JwtInvalidException(cd2.p("claim ", str, " does not exist"));
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        if ((ky1VarQ instanceof hz1) && (this.payload.q(str).i().R instanceof Boolean)) {
            return Boolean.valueOf(this.payload.q(str).e());
        }
        throw new JwtInvalidException(cd2.p("claim ", str, " is not a boolean"));
    }

    public Instant getExpiration() throws JwtInvalidException {
        return getInstant("exp");
    }

    public Instant getIssuedAt() throws JwtInvalidException {
        return getInstant("iat");
    }

    public String getIssuer() throws JwtInvalidException {
        return getStringClaimInternal("iss");
    }

    public String getJsonArrayClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            throw new JwtInvalidException(cd2.p("claim ", str, " does not exist"));
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        if (ky1VarQ instanceof ux1) {
            return this.payload.q(str).g().toString();
        }
        throw new JwtInvalidException(cd2.p("claim ", str, " is not a JSON array"));
    }

    public String getJsonObjectClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            throw new JwtInvalidException(cd2.p("claim ", str, " does not exist"));
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        if (ky1VarQ instanceof bz1) {
            return this.payload.q(str).h().toString();
        }
        throw new JwtInvalidException(cd2.p("claim ", str, " is not a JSON object"));
    }

    public String getJsonPayload() {
        return this.payload.toString();
    }

    public String getJwtId() throws JwtInvalidException {
        return getStringClaimInternal("jti");
    }

    public Instant getNotBefore() throws JwtInvalidException {
        return getInstant("nbf");
    }

    public Double getNumberClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            throw new JwtInvalidException(cd2.p("claim ", str, " does not exist"));
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        if ((ky1VarQ instanceof hz1) && (this.payload.q(str).i().R instanceof Number)) {
            return Double.valueOf(this.payload.q(str).f());
        }
        throw new JwtInvalidException(cd2.p("claim ", str, " is not a number"));
    }

    public String getStringClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        return getStringClaimInternal(str);
    }

    public String getSubject() throws JwtInvalidException {
        return getStringClaimInternal("sub");
    }

    public String getTypeHeader() throws JwtInvalidException {
        if (this.typeHeader.isPresent()) {
            return this.typeHeader.get();
        }
        throw new JwtInvalidException("type header is not set");
    }

    public boolean hasAudiences() {
        return this.payload.R.containsKey("aud");
    }

    public boolean hasBooleanClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            return false;
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        return (ky1VarQ instanceof hz1) && (this.payload.q(str).i().R instanceof Boolean);
    }

    public boolean hasExpiration() {
        return this.payload.R.containsKey("exp");
    }

    public boolean hasIssuedAt() {
        return this.payload.R.containsKey("iat");
    }

    public boolean hasIssuer() {
        return this.payload.R.containsKey("iss");
    }

    public boolean hasJsonArrayClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            return false;
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        return ky1VarQ instanceof ux1;
    }

    public boolean hasJsonObjectClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            return false;
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        return ky1VarQ instanceof bz1;
    }

    public boolean hasJwtId() {
        return this.payload.R.containsKey("jti");
    }

    public boolean hasNotBefore() {
        return this.payload.R.containsKey("nbf");
    }

    public boolean hasNumberClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            return false;
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        return (ky1VarQ instanceof hz1) && (this.payload.q(str).i().R instanceof Number);
    }

    public boolean hasStringClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.R.containsKey(str)) {
            return false;
        }
        ky1 ky1VarQ = this.payload.q(str);
        ky1VarQ.getClass();
        return (ky1VarQ instanceof hz1) && (this.payload.q(str).i().R instanceof String);
    }

    public boolean hasSubject() {
        return this.payload.R.containsKey("sub");
    }

    public boolean hasTypeHeader() {
        return this.typeHeader.isPresent();
    }

    public boolean isNullClaim(String str) {
        JwtNames.validate(str);
        try {
            return this.payload.q(str) instanceof xy1;
        } catch (ez1 unused) {
            return false;
        }
    }

    public String toString() {
        bz1 bz1Var = new bz1();
        if (this.typeHeader.isPresent()) {
            bz1Var.m("typ", new hz1(this.typeHeader.get()));
        }
        return bz1Var + "." + this.payload;
    }

    private RawJwt(Builder builder) {
        if (!builder.payload.R.containsKey("exp") && !builder.withoutExpiration) {
            throw new IllegalArgumentException("neither setExpiration() nor withoutExpiration() was called");
        }
        if (builder.payload.R.containsKey("exp") && builder.withoutExpiration) {
            throw new IllegalArgumentException("setExpiration() and withoutExpiration() must not be called together");
        }
        this.typeHeader = builder.typeHeader;
        this.payload = builder.payload.d();
    }

    private RawJwt(Optional<String> optional, String str) throws JwtInvalidException {
        this.typeHeader = optional;
        this.payload = JsonUtil.parseJson(str);
        validateStringClaim("iss");
        validateStringClaim("sub");
        validateStringClaim("jti");
        validateTimestampClaim("exp");
        validateTimestampClaim("nbf");
        validateTimestampClaim("iat");
        validateAudienceClaim();
    }
}
