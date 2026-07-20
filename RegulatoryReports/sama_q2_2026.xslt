<?xml version="1.0" encoding="UTF-8"?>
<!--
  SAMA Q2 2026 regulatory report template.
  Related: KAN-63 — 4 field renames + 2 new required fields per SAMA April 2026 schema update.
-->
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
  <xsl:output method="xml" indent="yes"/>

  <xsl:template match="/">
    <sama-q2-report schema-version="2026.4">
      <dep_amount_sar>       <xsl:value-of select="/report/deposits/@sar"/></dep_amount_sar>
      <retail_lending_balance_sar>  <xsl:value-of select="/report/lending/retail/@sar"/></retail_lending_balance_sar>
      <corporate_lending_balance_sar><xsl:value-of select="/report/lending/corporate/@sar"/></corporate_lending_balance_sar>
      <npl_ratio_percent>    <xsl:value-of select="/report/npl/@percent"/></npl_ratio_percent>
      <basel_iii_lcr_ratio>  <xsl:value-of select="/report/basel/@lcr"/></basel_iii_lcr_ratio>
      <basel_iii_nsfr_ratio> <xsl:value-of select="/report/basel/@nsfr"/></basel_iii_nsfr_ratio>
    </sama-q2-report>
  </xsl:template>
</xsl:stylesheet>

// touch for KAN-63
