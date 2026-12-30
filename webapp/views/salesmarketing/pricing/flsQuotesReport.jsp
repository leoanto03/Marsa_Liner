<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
 <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel panel-default panel-default-form">
   <!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Sales & Marketing</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Pricing</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">FLS Quotes Report</a>
    </li>
   </ol> -->
  </div>
  <div class="panel-body">
   <form class="form-horizontal" ng-submit="search(quotation)">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">POL</label>
        <div class="col-md-7">
         <selectivity list="portList" property="pol" id="pol_id" object="quotation.pol"></selectivity>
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
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-3 control-label">POD</label>
        <div class="col-md-7">
         <selectivity list="portList" property="pod" id="pod_id" object="quotation.pod"></selectivity>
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
  <div class="panel-body">
     <table class="table table-striped b-t b-light" ng-show="reportData!=''">
     <tr>
     <th>POL</th>
     <th>POD</th>
     <th>MLO</th>
     <th>Top 10 Rates for D20</th>
     <th>No Of Teus</th>
     </tr>
    <tr  ng-repeat="(trIndex, obj)  in reportData.details">
     <td><span ng-show="reportData.details[trIndex].pol!=reportData.details[trIndex-1].pol">{{obj.pol}}</span></td>
     <td><span ng-show="reportData.details[trIndex].pod!=reportData.details[trIndex-1].pod">{{obj.pod}}</span></td>
     <td>{{obj.mlo}}</td>
     <td>{{obj.avgRate}}</td>
     <td>{{obj.teus}}</td>
    
    </tr>
     <tr></tr>
      <tr>
     <td colspan=5>
     </td>
     </tr></table>
        <table class="table table-striped b-t b-light"  ng-show="reportData!=''">
      <tr><th>POL</th>
     <th>POD</th>
     <th>Total Average For D20 Rate</th></tr>
     
       <tr><td>{{reportData.pol}}</td>
     <td>{{reportData.pod}}</td>
     <td>{{reportData.totalAvg}}</td></tr>
     
      </table>
    
  </div>
 </div>
</div>
