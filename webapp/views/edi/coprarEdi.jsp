<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>EDI</a></li>
				<li><a x-ui-sref="app.operations.loading">COPRAR EDI</a></li>

			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="loadingSummaryListForm">
				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">EDI Type</label>
								<div class="col-md-7" style="padding-top: 7px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" name="load"
											ng_model="coprarEdi.Editype" value="load" checked="checked"
											name="load"> <i></i> Load
										</label>
									</div>
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" name="load"
											ng_model="coprarEdi.Editype" value="discharge"
											checked="checked" name="discharge"> <i></i> Discharge
										</label>
									</div>
								</div>

							</div>

						</fieldset>

					</div>



					<div class="col-sm-12 col-md-3 col-lg-3" ng-if="check">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage </label>
								<div class="col-md-7">
									<selectivity list="voyageList" ng-model="coprarEdi.voyage"
										property="coprarEdi.voyage" name="voyage" object="voyage"></selectivity>
								</div>
							</div>
							
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3" >
						<fieldset>
						<!-- <div class="form-group ">
								<label class="col-md-5 control-label">Shipment Terms</label>
								<div class="col-md-7">
									<selectivity list="shipmentList"
										property="coprarEdi.shipmentterms" id="shipmentterms"
										object="shipmentterms" ng-model="coprarEdi.shipmentterms"></selectivity>
								</div>
							</div> -->
							
							
								<div class="form-group">
										<label class="col-md-5 control-label" > Shipment Terms
										</label>
										
										<div class="col-md-4" >
											<select id="txtShipment" multiple="multiple" name="multiselect[]" ng-model="coprarEdi.shipmentterms"
											 ng-options="option.text for option in shipmentList" >    
											    <!-- <option data-ng-repeat="option in portList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>  -->
											</select>
										</div>	
								
								
						</div>
							
							
							
<!-- 							<div class="form-group"> -->
<!-- 								<label class="col-md-5 control-label">POL</label> -->
<!-- 								<div class="col-md-7"> -->
<!-- 									<selectivity list="voyagePolList" ng-model="coprarEdi.pol" -->
<!-- 										property="coprarEdi.pol" name="pol"></selectivity> -->
<!-- 								</div> -->
<!-- 							</div> -->
						</fieldset>
					</div>


					<div class="col-sm-12 col-md-3 col-lg-3" ng-if="discharge">
						<fieldset>
<!-- 							<div class="form-group"> -->
<!-- 								<label class="col-md-5 control-label">POD</label> -->
<!-- 								<div class="col-md-7"> -->
<!-- 									<selectivity list="voyagePodList" ng-model="coprarEdi.pod" -->
<!-- 										property="coprarEdi.pod" name="pod"></selectivity> -->
<!-- 								</div> -->
<!-- 							</div> -->

							<div ng-if="discharge">

								<div class="form-group">
									<label class="col-md-5 control-label">Discharge
										Rotation No</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											name="disrotno" id="disrotno" ng-model="coprarEdi.disrotno" />

									</div>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<div>
							<div class="form-group" ng-if="load">
								<label class="col-md-5 control-label">Load Rotation No</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="loadrotno"
										ng-model="coprarEdi.loadrotno" property="coprarEdi.loadrotno">

								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>


		<!-- 		<span> -->
		<div align="center">
			<div>
				<button id="LoadEdi" class="btn btn-success"
					data-ng-click="LoadEDi(coprarEdi.voyage)" type="button">
					Generate</button>
			</div>



			<a id="ediExport" style="display: none" href="" download=""></a>
		</div>


		<!-- 			</form> -->
	</div>
</div>


</div>
</div>
<script type="text/ng-template" id="myModalContentl">
<div class="modal-header"></div>
<div class="row">
<div class="col-lg-12">
		<div class="form-group">
<h4 class="padding-left-10">{{errorName}}</h4>
		</div>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</div>
</div>
</script>
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  
	accept=".xls,.xlsx" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/Loading_summary.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadLoadingSummary()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>