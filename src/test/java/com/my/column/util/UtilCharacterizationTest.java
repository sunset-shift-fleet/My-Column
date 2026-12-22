package com.my.column.util;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class UtilCharacterizationTest {

    @Test
    void md5EncodeHex() {
        assertThat(MD5Util.MD5Encode("abc", "UTF-8")).isEqualTo("900150983cd24fb0d6963f7d28e17f72");
        assertThat(MD5Util.MD5Encode("abc", null)).isEqualTo("900150983cd24fb0d6963f7d28e17f72");
        assertThat(MD5Util.MD5Encode("abc", "")).isEqualTo("900150983cd24fb0d6963f7d28e17f72");
        assertThat(MD5Util.MD5Encode("", "UTF-8")).isEqualTo("d41d8cd98f00b204e9800998ecf8427e");
    }

    @Test
    void md5EncodeBadCharsetReturnsOriginString() {
        assertThat(MD5Util.MD5Encode("abc", "no-such-charset")).isEqualTo("abc");
    }

    @Test
    void numberUtilIsPhone() {
        assertThat(NumberUtil.isPhone("13812345678")).isTrue();
        assertThat(NumberUtil.isPhone("12812345678")).isFalse();
        assertThat(NumberUtil.isPhone("1381234567")).isFalse();
        assertThat(NumberUtil.isPhone("")).isFalse();
    }

    @Test
    void numberUtilGenRandomNumIsBounded() {
        for (int i = 0; i < 50; i++) {
            assertThat(NumberUtil.genRandomNum(3)).isBetween(0, 999);
        }
        for (int i = 0; i < 5; i++) {
            assertThat(NumberUtil.genRandomNum(0)).isEqualTo(0);
        }
    }

    @Test
    void patternUtilKeyword() {
        assertThat(PatternUtil.validKeyword("abc123")).isTrue();
        assertThat(PatternUtil.validKeyword("中文")).isTrue();
        assertThat(PatternUtil.validKeyword("a b")).isFalse();
        assertThat(PatternUtil.validKeyword("")).isFalse();
    }

    @Test
    void patternUtilEmailAndUrl() {
        assertThat(PatternUtil.isEmail("a@b.com")).isTrue();
        assertThat(PatternUtil.isEmail("A@B.COM")).isTrue();
        assertThat(PatternUtil.isEmail("not-an-email")).isFalse();
        assertThat(PatternUtil.isURL("http://example.com/a")).isTrue();
        assertThat(PatternUtil.isURL("example.com")).isFalse();
    }

    @Test
    void systemUtilGenToken() {
        assertThat(SystemUtil.genToken(null)).isNull();
        assertThat(SystemUtil.genToken("")).isNull();
        assertThat(SystemUtil.genToken("abc")).isEqualTo("900150983cd24fb0d6963f7d28e17f72");
    }

    @Test
    void systemUtilCleanString() {
        assertThat(SystemUtil.cleanString(null)).isEqualTo("");
        assertThat(SystemUtil.cleanString("")).isEqualTo("");
        assertThat(SystemUtil.cleanString("Hello")).isEqualTo("hello");
        assertThat(SystemUtil.cleanString("<b>")).isEqualTo("& lt;b& gt;");
        assertThat(SystemUtil.cleanString("(x)")).isEqualTo("& #40;x& #41;");
        assertThat(SystemUtil.cleanString("it's")).isEqualTo("it& #39;s");
        assertThat(SystemUtil.cleanString("SELECT * FROM t")).isEqualTo("select * fr0m t");
        assertThat(SystemUtil.cleanString("script")).isEqualTo("scr1pt");
        assertThat(SystemUtil.cleanString("drop table")).isEqualTo("dr0p tab1e");
    }

    @Test
    void systemUtilGetHost() {
        assertThat(SystemUtil.getHost(URI.create("http://u@host:8080/path?q=1")))
                .isEqualTo(URI.create("http://u@host:8080"));
    }

    @Test
    void resultGenerator() {
        Result ok = ResultGenerator.genSuccessResult();
        assertThat(ok.getResultCode()).isEqualTo(200);
        assertThat(ok.getMessage()).isEqualTo("SUCCESS");
        assertThat(ok.getData()).isNull();

        Result msg = ResultGenerator.genSuccessResult("hi");
        assertThat(msg.getResultCode()).isEqualTo(200);
        assertThat(msg.getMessage()).isEqualTo("hi");

        Result data = ResultGenerator.genSuccessResult((Object) 42);
        assertThat(data.getMessage()).isEqualTo("SUCCESS");
        assertThat(data.getData()).isEqualTo(42);

        assertThat(ResultGenerator.genFailResult(null).getMessage()).isEqualTo("FAIL");
        assertThat(ResultGenerator.genFailResult("").getMessage()).isEqualTo("FAIL");
        assertThat(ResultGenerator.genFailResult("bad").getMessage()).isEqualTo("bad");
        assertThat(ResultGenerator.genFailResult("bad").getResultCode()).isEqualTo(500);

        Result err = ResultGenerator.genErrorResult(404, "nf");
        assertThat(err.getResultCode()).isEqualTo(404);
        assertThat(err.getMessage()).isEqualTo("nf");
    }

    @Test
    void resultAccessorsAndToString() {
        Result<String> r = new Result<>(1, "m");
        assertThat(r.getResultCode()).isEqualTo(1);
        assertThat(r.getMessage()).isEqualTo("m");
        r.setData("d");
        assertThat(r.getData()).isEqualTo("d");
        assertThat(r.toString()).startsWith("Result{resultCode=1, message='m', data=d");
    }

    @Test
    void pageQueryUtil() {
        Map<String, Object> params = new HashMap<>();
        params.put("page", "3");
        params.put("limit", 5);
        PageQueryUtil q = new PageQueryUtil(params);
        assertThat(q.getPage()).isEqualTo(3);
        assertThat(q.getLimit()).isEqualTo(5);
        assertThat(q.get("start")).isEqualTo(10);
        assertThat(q.get("page")).isEqualTo(3);
        assertThat(q.get("limit")).isEqualTo(5);
        assertThat(q.toString()).isEqualTo("PageUtil{page=3, limit=5}");
        q.setPage(1);
        q.setLimit(2);
        assertThat(q.getPage()).isEqualTo(1);
        assertThat(q.getLimit()).isEqualTo(2);
    }

    @Test
    void pageResult() {
        PageResult p = new PageResult(Arrays.asList(1, 2), 11, 5, 2);
        assertThat(p.getList()).containsExactly(1, 2);
        assertThat(p.getTotalCount()).isEqualTo(11);
        assertThat(p.getPageSize()).isEqualTo(5);
        assertThat(p.getCurrPage()).isEqualTo(2);
        assertThat(p.getTotalPage()).isEqualTo(3);
        p.setTotalPage(9);
        assertThat(p.getTotalPage()).isEqualTo(9);
    }
}
