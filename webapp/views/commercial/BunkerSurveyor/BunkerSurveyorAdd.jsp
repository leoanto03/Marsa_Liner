<style>
 .example {
    padding: 10px;
    border: 1px solid #ccc;
}
#drop_zone {
    border: 2px dashed #bbb;
    -moz-border-radius: 5px;
    -webkit-border-radius: 5px;
    border-radius: 5px;
    padding: 25px;
    text-align: center;
    font: 20pt bold'Vollkorn';
    color: #bbb;
}
#drop_zone:hover {
    border: 2px dashed #666666;
    color: #666666;
}
.thumb {
    height: 75px;
    border: 1px solid #000;
    margin: 10px 5px 0 0;
}
#progress_bar {
    margin: 10px 0;
    padding: 3px;
    border: 1px solid #000;
    font-size: 14px;
    clear: both;
    opacity: 0;
    -o-transition: opacity 1s linear;
    -moz-transition: opacity 1s linear;
    -webkit-transition: opacity 1s linear;
    -ms-transition: opacity 1s linear;
}
#progress_bar.loading {
    opacity: 1.0;
}
#progress_bar .percent {
    background-color: #99ccff;
    height: auto;
    width: 0;
}
#byte_content {
    margin: 5px 0;
    max-height: 100px;
    overflow-y: auto;
    overflow-x: hidden;
}
#byte_range {
    margin-top: 5px;
}

</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="TenderCalenderForm" novalidate
				method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Surveyor Type <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="surveyorTypeList" property="bunker.type"
										id="type" name="type" ng-model="bunker.type"
										validation="required" friendly-name="Surveyor Type"
										form-name="TenderCalenderForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Vessel <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type !='Bunker Quantity Survey'">
									<selectivity list="vesselList" name="vessel"
										property="bunker.vessel" id="vessel" ng-model="bunker.vessel"
										validation="required" friendly-name="Vessel"
										form-name="TenderCalenderForm"></selectivity>
								</div>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey'">
									<selectivity list="vesselList" name="vessel"
										property="bunker.vessel" id="vessel" ng-model="bunker.vessel"
										validation="required" friendly-name="Vessel"
										form-name="TenderCalenderForm"></selectivity>
									<!-- <input type="text" class="form-control input-sm" name="port"
										property="bunker.vessel" id="vessel" ng-model="bunker.vessel"
										validation="required" friendly-name="Vessel"
										form-name="TenderCalenderForm"> -->
								</div>
								<div class="col-md-4"
									ng-if="(bunker.type !='Bunker Quantity Survey' && isEdit)">
									<selectivity list="vesselList" name="vessel"
										property="bunker.vessel" id="vessel" ng-model="bunker.vessel"
										disabled></selectivity>
								</div>
								<div class="col-md-4"
									ng-if="(bunker.type ==='Bunker Quantity Survey'  && isEdit )">
									<input type="text" class="form-control input-sm" name="port"
										property="bunker.vessel" id="vessel" ng-model="bunker.vessel"
										validation="required" friendly-name="Vessel"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"> Voyage No. <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type !='Bunker Quantity Survey'">
									<selectivity list="voyageList" property="bunker.voyage"
										id="voyage" name="voyage" ng-model="bunker.voyage"
										validation="required" friendly-name="Voyage"
										form-name="TenderCalenderForm"></selectivity>
								</div>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey'">
									<selectivity list="voyageList" property="bunker.voyage"
										id="voyage" name="voyage" ng-model="bunker.voyage"
										validation="required" friendly-name="Voyage"
										form-name="TenderCalenderForm"></selectivity>
									<!-- <input type="text" class="form-control input-sm" name="voyage"
										property="bunker.voyage" id="voyage" ng-model="bunker.voyage"
										validation="required" friendly-name="Voyage"
										form-name="TenderCalenderForm"> -->
								</div>
								<div class="col-md-4" ng-if="isEdit">
									<input type="text" class="form-control input-sm" name="voyage"
										property="bunker.voyage" id="voyage" ng-model="bunker.voyage"
										validation="required" friendly-name="Voyage"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"
									ng-if="bunker.type ==='Bunker Quantity Survey' ">
									Bunker Confirmation Number <span style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey' && !isEdit">
									<selectivity list="bunkerList" name="bunkerconfNumber"
										property="bunker.bunkerconfNumber" id="bunkerconfNumber"
										ng-model="bunker.bunkerconfNumber"></selectivity>
								</div>


							</div>

							
							<div class="form-group">
								<label class="col-md-4 control-label" ng-if="isEdit">
									Bunker Confirmation Number <span style="color: red;"> *</span>
								</label>
								<div class="col-md-4" ng-if="isEdit">
									<input type="text" class="form-control input-sm"
										name="bunkerconfNumber" property="bunker.bunkerconfNumber"
										id="bunkerconfNumber" ng-model="bunker.bunkerconfNumber"
										validation="required" friendly-name="bunkerconfNumber"
										form-name="TenderCalenderForm" disabled>
								</div>


							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Date of Survey <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type !='Bunker Quantity Survey'">
									<ng-bs3-datepicker data-ng-model="bunker.surveyorDate"
										date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
										name="surveyorDate" id="surveyorDate" validation="required"
										friendly-name="Date of Survey" form-name="TenderCalenderForm" />
								</div>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey'">
									<ng-bs3-datepicker data-ng-model="bunker.surveyorDate"
										date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
										name="surveyorDate" id="surveyorDate" validation="required"
										friendly-name="Date of Survey" form-name="TenderCalenderForm" />
								</div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Port <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type !='Bunker Quantity Survey'">
									<selectivity list="polList" property="bunker.port"
										ng-model="bunker.port" id="port" name="port"
										validation="required" friendly-name="Port"
										form-name="TenderCalenderForm"></selectivity>
								</div>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey'">
									<input type="text" class="form-control input-sm" name="port"
										property="bunker.port" id="port" name="port"
										ng-model="bunker.port" validation="required"
										friendly-name="Port" form-name="TenderCalenderForm">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Invoice No<!--  <span
									style="color: red;"> *</span> -->
								</label>
								<div class="col-md-4">


									<input type="text" class="form-control input-sm" name="inv"
										property="bunker.inv" id="inv" name="inv"
										ng-model="bunker.inv" validation="required"
										friendly-name="inv" form-name="TenderCalenderForm">

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Surveyor <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type !='Bunker Quantity Survey'">
									<selectivity list="supplierList" property="bunker.surveyor"
										id="surveyor" name="surveyor" ng-model="bunker.surveyor"
										validation="required" friendly-name="Surveyor"
										form-name="TenderCalenderForm"></selectivity>
								</div>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey'">
									<selectivity list="supplierList" property="bunker.surveyor"
										id="surveyor" name="surveyor" ng-model="bunker.surveyor"
										validation="required" friendly-name="Surveyor"
										form-name="TenderCalenderForm"></selectivity>
								</div>
							</div>

							<!-- <div class="form-group">
								<label class="col-md-4 control-label"> Currency <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									>
									<selectivity list="currencyList" property="bunker.currencyCode"
										id="currencyCode" name="currencyCode" ng-model="bunker.currencyCode"
										 friendly-name="currencyCode"
										form-name="TenderCalenderForm"></selectivity>
								</div>
								
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Rate <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">


									<input type="text" class="form-control input-sm"
										name="rate" property="bunker.rate" id="rate"
										name="rate" ng-model="bunker.rate"
									ng-keyup="tcToBcAmtCalculation(bunker.rate)"
									 friendly-name="rate"
										form-name="TenderCalenderForm">

								</div>
								
							</div> -->
							<div class="row">
								<div style="position: absolute; left: 70%; width: 130px;">
									<input id="currencyCode" name="currencyCode" disabled
										ng-model="bunker.currencyCode" friendly-name="currencyCode"
										form-name="TenderCalenderForm" placeholder="Currency"> 


								</div>
<!-- 								<div style="position: absolute; left: 95%; width: 130px;"> -->

<!-- 									<input type="text" class="form-control input-sm" name="rate" -->
<!-- 										property="bunker.rate" id="rate" name="rate" -->
<!-- 										ng-model="bunker.rate" -->
<!-- 										ng-keyup="tcToBcAmtCalculation(bunker.rate)" -->
<!-- 										friendly-name="rate" form-name="TenderCalenderForm" -->
<!-- 										placeholder="Rate"> -->

<!-- 								</div> -->
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Surveyor Fee
									<span style="color: red;"> *</span>
								</label>
								<div class="col-md-4">


									<input type="text" class="form-control input-sm"
										name="surveyFee" property="bunker.surveyFee" id="surveyFee"
										name="surveyFee" ng-model="bunker.surveyFee"
										validation="required" friendly-name="Port"
										form-name="TenderCalenderForm">

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Remarks <span
									style="color: red;"> * </span>
								</label>
								<div class="col-md-4">								
									<textarea rows="5" cols="20"
										property="bunker.remarks" id="remarks" name="remarks"
										ng-model="bunker.remarks" friendly-name="Remarks" validation="required"
										class="form-control input-sm" form-name="TenderCalenderForm"></textarea>
								</div>
							</div>


							<div class="form-group"
								ng-if="bunker.type ==='Bunker Quantity Survey'">
								<label class="col-md-4 control-label"> Quantity (MT)<span style="color: red;"> </span>
								</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										name="quantity" property="bunker.quantity" id="quantity"
										name="quantity" ng-model="bunker.quantity"
										friendly-name="Quantity" form-name="TenderCalenderForm">
								</div>
							</div>

							<div class="form-group"
								ng-if="bunker.type !='Bunker Quantity Survey'">
								<label class="col-md-4 control-label"> FO Quantity <span
									style="color: red;"> </span>
								</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										name="quantity" property="bunker.foquantity" id="foquantity"
										name="quantity" ng-model="bunker.foquantity"
										friendly-name="Quantity" form-name="TenderCalenderForm">
								</div>
							</div>

							<div class="form-group"
								ng-if="bunker.type !='Bunker Quantity Survey'">
								<label class="col-md-4 control-label"> GO Quantity <span
									style="color: red;"> </span>
								</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										name="quantity" property="bunker.goquantity" id="goquantity"
										name="quantity" ng-model="bunker.goquantity"
										friendly-name="Quantity" form-name="TenderCalenderForm">
								</div>
							</div>
						</fieldset>
					</div>

					<!-- <div class="row book-widget-row">
					<div class="col-sm-12 col-md-7 col-lg-7">
					
					<div class="form-group" >							
							<label class="col-md-5 control-label">File Upload </label>
								<div class="col-md-7">
								<div class="input-group">
								 <input type="file" class="form-control btn-primary" name="excelfile"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
					</div>
					<div class="col-sm-12 col-md-5 col-lg-5">
						<div class="" ng-repeat="(tIndex, filelist) in bunker.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.bunkerCode!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
											
											<div ng-if="filelist.bunkerCode==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
					</div> -->

					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-7 col-lg-7">

							<div class="form-group">
								<label class="col-md-5 control-label">File Upload </label>
								<div class="col-md-7">
								<div class="example">
									<input type="file" style="width: 0px; height: 0%;" id="files1" 
										name="files1[]" multiple />
									<div id="drop_zone"
										onclick="dropzone=true; document.getElementById('files1').click();/*click on hidden input button onclick by this div*/">Drop
										files here or click to upload</div>
									<button onclick="abortRead();">Cancel loading files</button>
									<div id="progress_bar">
										<div class="percent">0%</div>
									</div>
									<output id="file_list3"></output>
								</div>
							</div>
						</div>
					</div>
					</div>

					<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button ng-model="add" class="btn btn-success" ng-if="!isEdit"
								type="button" class="btn btn-success"
								ng-click="save(TenderCalenderForm,tenderCalendar)">
								<i class="fa fa-save"></i> Save
							</button>
							<button ng-model="add" class="btn btn-success" ng-if="isEdit"
								type="button" class="btn btn-success"
								ng-click="update(TenderCalenderForm,tenderCalendar)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>

							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>