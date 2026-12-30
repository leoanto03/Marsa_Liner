<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" ng-submit="search(quotation)">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">Service</label>
        <div class="col-md-7">
         <selectivity list="sectorList" property="sector" id="sector_id" object="quotation.sector"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Valid From </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control input-sm" name="validFrom" id="validFrom" ng-model="quotation.validFrom" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">POL</label>
        <div class="col-md-7">
         <div id="polList" class="selectivity-input example-input selectivity-slot   pol_sel ">
          <div class="selectivity-single-select">
           <input type="text" class="selectivity-single-select-input  " ng-model="pol">
           <div class="selectivity-single-result-container">
            <div class="selectivity-placeholder"></div>
           </div>
           <i class="fa fa-sort-desc selectivity-caret"></i>
          </div>
         </div>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-3 control-label">Surcharge</label>
        <div class="col-md-7">
         <selectivity list="surchargeList" property="surcharge" id="surcharge_id" object="quotation.surcharge"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-3 control-label">Valid To </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="quotation.validTo" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-3 control-label">POD</label>
        <div class="col-md-7">
         <div id="podList" class="selectivity-input example-input selectivity-slot   pod_sel ">
          <div class="selectivity-single-select">
           <input type="text" class="selectivity-single-select-input  " ng-model="pod">
           <div class="selectivity-single-result-container">
            <div class="selectivity-placeholder"></div>
           </div>
           <i class="fa fa-sort-desc selectivity-caret"></i>
          </div>
         </div>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="content">
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
         <security:authorize access="hasRole('${form_code}_${add}')">
          <button class="btn btn-success" type="submit" tooltip="Search">Submit</button></security:authorize>
          <button class="btn btn-info" type="reset" tooltip="Reset">Reset</button>
         </div>
        </div>
       </div>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
