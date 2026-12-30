<style>
.ngdialog-overlay {
	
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
		<div class="panel-body">
			<form class="form-horizontal" novalidate name="jvreportform">
				<div class="row book-widget-row"
					style="display: flex; justify-content: center;">

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">Sector</label>
								<div class="col-md-8">
									<select id="sector" multiple="multiple" name="sector"
										ng-model="pqreport.lsector"
										ng-options="option.id for option in sectorList"
										property="pqreport.sector" id="sector">
									</select>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Voyage</label>
								<div class="col-md-8">
									<select id="voyage" multiple="multiple" name="voyage"
										ng-model="pqreport.lvoyage"
										ng-options="option.id for option in voyageList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in voyageList"
											value="{{getOptionId(option)}}"
											data-ng-bind-template="{{option.voyage}}"></option>
									</select>
								</div>
							</div>

						</fieldset>
					</div>
					<!-- <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                          
                        </fieldset>
                    </div> -->


					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Sailing From Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="fromdateDate">
										<input type="text" class="form-control input-sm"
											name="fromdate" id="fromdate" ng-model="pqreport.fromDate"
											placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Sailing To Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="todateDate">
										<input type="text" class="form-control input-sm" name="todate"
											id="todate" ng-model="pqreport.toDate"
											placeholder='dd/mm/yyyy' friendly-name="TO DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

						</fieldset>
					</div>
					<!-- <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            
                        </fieldset>
                    </div> -->
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">

							<button type="button" class="btn btn-primary"
								ng-click="excelRevPq()">Excel Report</button>
								<a id="tbPdfExport" stype="display:none" href="filePath/{{filename}}" download="{{filename}}"></a>
								
							<button type="button" ng-click="reset()" class="btn btn-info"
								tooltip="Reset">
								<i class="fa fa-undo"></i> Reset
							</button>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
