<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
 </div>
 <div class="panel body">
  <form class="form-horizontal" name="invoiceReasonCheckForm" role="form" novalidate>
   <div class="row book-widget-row">
    <div class="col-sm-12 col-md-6">
     <fieldset>
      <div class="form-group form-group-label-left">
       <label class="col-md-4 col-md-offset-1 control-label">BL No.<span style="color: red;">*</span></label>
       <div class="col-md-6">
        <selectivity list="blList" property="reasonData.blNo" id="bl_no"></selectivity>
       </div>
      </div>
      <div class="form-group form-group-label-left">
       <label class="col-md-4 col-md-offset-1 control-label">Quotation No.<span style="color: red;">*</span></label>
       <div class="col-md-6">
        <selectivity list="quotationList" property="reasonData.quotationNo" id="quotation_no"></selectivity>
       </div>
      </div>
     </fieldset>
    </div>
   </div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <security:authorize access="hasRole('${form_code}_${view}')">
       <button class="btn btn-success" type="button" ng-click="findReason()">Find Reason</button>
      </security:authorize>
      <button class="btn btn-info" type="button" ng-click="reset()">
       <i class="fa fa-undo"></i> Reset
      </button>
     </div>
    </div>
   </div>
  </form>
 </div>

 <div class="panel body" ng-show="result">
  <div class="row">
   <div class="col-md-6">
    <div class="panel panel-default">
     <div class="panel-heading font-bold">Bill of Lading / Loading</div>
     <table class="table table-bordered table-striped">
      <tr><td>BL No.</td><td ng-bind="result.blNo"></td></tr>
      <tr><td>Vessel</td><td ng-bind="result.vessel"></td></tr>
      <tr><td>Voyage</td><td ng-bind="result.voyage"></td></tr>
      <tr><td>Sector</td><td ng-bind="result.sector"></td></tr>
      <tr><td>POL (ISO)</td><td>{{result.pol}} <span ng-show="result.polIso">({{result.polIso}})</span></td></tr>
      <tr><td>POD (ISO)</td><td>{{result.pod}} <span ng-show="result.podIso">({{result.podIso}})</span></td></tr>
      <tr><td>FPOD (ISO)</td><td>{{result.fpod}} <span ng-show="result.fpodIso">({{result.fpodIso}})</span></td></tr>
      <tr><td>Customer</td><td ng-bind="result.customer"></td></tr>
      <tr><td>Slot</td><td ng-bind="result.slot"></td></tr>
      <tr><td>Sub-slot</td><td ng-bind="result.subSlot"></td></tr>
      <tr><td>Stack</td><td ng-bind="result.stack"></td></tr>
      <tr><td>Billing Terms</td><td ng-bind="result.billingTerms"></td></tr>
      <tr><td>Special Terms</td><td ng-bind="result.specialTerms"></td></tr>
      <tr><td>Sailing Date</td><td ng-bind="result.sailingDate"></td></tr>
     </table>
    </div>
   </div>
   <div class="col-md-6">
    <div class="panel panel-default">
     <div class="panel-heading font-bold">Quotation</div>
     <table class="table table-bordered table-striped">
      <tr><td>Quotation No.</td><td ng-bind="result.quotationNo"></td></tr>
      <tr><td>Quotation Type</td><td ng-bind="result.quoteType"></td></tr>
      <tr><td>Quote POL (ISO)</td><td>{{result.quotePol}} <span ng-show="result.quotePolIso">({{result.quotePolIso}})</span></td></tr>
      <tr><td>Quote POD (ISO)</td><td>{{result.quotePod}} <span ng-show="result.quotePodIso">({{result.quotePodIso}})</span></td></tr>
      <tr><td>Quote POT (ISO)</td><td>{{result.quotePot}} <span ng-show="result.quotePotIso">({{result.quotePotIso}})</span></td></tr>
      <tr><td>Container Type</td><td ng-bind="result.quoteContainerType"></td></tr>
      <tr><td>Terms of Shipment</td><td ng-bind="result.quoteTerms"></td></tr>
      <tr><td>Validity</td><td>{{result.validFrom}} <span ng-show="result.validTill">- {{result.validTill}}</span></td></tr>
      <tr><td>Payer</td><td ng-bind="result.quotePayer"></td></tr>
     </table>
    </div>
   </div>
  </div>
  <div class="row">
   <div class="col-md-12">
    <div class="alert" ng-class="{'alert-success': result.matched, 'alert-danger': !result.matched}">
     <strong ng-show="!result.matched">Not invoiced &mdash; reason</strong>
     <strong ng-show="result.matched">Eligible for invoicing</strong>
     <span ng-show="result.department"> ({{result.department}})</span>
     <p ng-bind="result.reason" style="white-space: pre-line;"></p>
    </div>
   </div>
  </div>
 </div>
</div>
