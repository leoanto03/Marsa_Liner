<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<select id="txtvessel" multiple="multiple" name="vessel"
										ng-model="quotation.vessel"
										ng-options="option.vesselName for option in vesselList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in vesselList"
											value="{{getVesseleOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.vesselName}}"></option>
									</select>

								</div>
							</div>
							<div class="form-group">
        <label class="col-md-5 control-label">Valid From </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control input-sm" name="validFrom" id="validFrom" data-ng-model="quotation.validFrom" placeholder='dd/mm/yyyy' />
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
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<select id="txtVoyage" multiple="multiple" name="voyage"
										ng-model="quotation.voyage"
										ng-options="option.text for option in voyageList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in voyageList"
											value="{{getVoyageOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>
								</div>

							</div>
							<div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" data-ng-model="quotation.validTo" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
      </fieldset>
     </div>
     
    </div>
     <div class="row text-center">
      <div class="col-md-12 ">
       <div class="form-group">
           <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-info" type="button" tooltip="Excel Export" ng-click="exportData(quotation)">
         <i class="fa fa-export"></i> Excel Export
        </button>
        <a id="loadingUnitXLExport" style="display:none" href={{quotation.filePath}} download={{quotation.fileName}}></a>
       </security:authorize>
       
       <button class="btn btn-info" type="reset" tooltip="Reset" ng-click="resetData()">
        <i class="fa fa-undo"></i> Reset
       </button></div>
    
   <div class="excel"></div>
      </div>
     </div>
   
   </form>
  </div>
 </div>
</div>

