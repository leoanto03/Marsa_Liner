<style>
.tableinvoice {
	height: 400px;
}
.ngdialog {
	z-index: 1000;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 85%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tscondetaForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>

							<div class="form-group ">
								<label class="col-md-5 control-label">From Date</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="fromdateDate">
										<input type="text" class="form-control input-sm"
											name="fromdate" id="fromdate" ng-model="bunkerCon.fromdate"
											placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Service</label>
								<div class="col-md-7">
									<selectivity list="serviceList" property="bunkerCon.sector"
										id="sector" ng-model="bunkerCon.sector" name="sector"
										friendly-name="SECTOR" form-name="tscondetaForm"></selectivity>
								</div>
							</div>
							

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>

							<div class="form-group ">
								<label class="col-md-5 control-label">To Date</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="todateDate">
										<input type="text" class="form-control input-sm" name="todate"
											id="todate" ng-model="bunkerCon.todate"
											placeholder='dd/mm/yyyy' friendly-name="TO DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<!-- <selectivity list="vesselList" property="bunkerCon.vessel"
										id="vessel_id" ng-model="bunkerCon.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="tscondetaForm"></selectivity> -->
										
										<select id="vessel_id" multiple="multiple"  name="vessel_id" ng-model="bunkerCon.vesselName"
      ng-options="option.text for option in vesselList" data-dropdownmultiselect friendly-name="VESSEL" form-name="tscondetaForm">    
        <option data-ng-repeat="option.id in vesselList" value="{{getpolId(option)}}" data-ng-bind-template="{{option.sector}}"></option>
     </select>  
								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-5 control-label">VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="bunkerCon.voyage"
										id="voyage_id" ng-model="bunkerCon.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="tscondetaForm"></selectivity>
								</div>
							</div> -->
							
						</fieldset>
					</div>

				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-primary" data-ng-click="exportData()"
											type="button">
											<i class="fa fa-print"></i> Export Excel
										</button>
  										<a id="bunCostXLExport" style="display:none" href={{bunkerCon.filePath}} download={{bunkerCon.fileName}}></a>
									</div>
									<div class="excel"></div>

								</div>
							</div>
						</div>
					</div>
				</div>
		</div>

 
		</form>
	</div>
</div>
 
 
 
