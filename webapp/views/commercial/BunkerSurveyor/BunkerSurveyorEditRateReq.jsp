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
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>
						
							<div class="form-group">
								<label class="col-md-5 control-label">Survey Code</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="surveyNo"
										property="bunker.surveyNo" id="surveyNo" ng-model="bunker.surveyNo"
										friendly-name="Survey Code" form-name="TenderCalenderForm" disabled style="font-size: large;">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="port"
										property="bunker.vessel" id="vessel" ng-model="bunker.vessel"
										validation="required" friendly-name="Vessel"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Type of Survey <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<selectivity list="surveyorTypeList" property="bunker.type"
										id="type" name="type" ng-model="bunker.type"
										validation="required" friendly-name="Type of Survey"
										form-name="TenderCalenderForm"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Surveyor Fee<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="mgsulphur" ng-model="bunker.surveyFee"
										validation="required" friendly-name="Survey Fee"
										form-name="TenderCalenderForm" >
								</div>
							</div>
							
							<div class="form-group" ng-if="foquantityCon">
								<label class="col-md-5 control-label"> FO Quantity <span
									style="color: red;"> </span>
								</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="foquantity" property="bunker.foquantity" id="foquantity"
										ng-model="bunker.foquantity" validation="required"
										friendly-name="FO Quantity" form-name="TenderCalenderForm">
								</div>
							</div>
							
							<div class="form-group" ng-if="goquantityCon">
								<label class="col-md-5 control-label"> GO Quantity <span
									style="color: red;"> </span>
								</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="goquantity" property="bunker.goquantity" id="goquantity"
										ng-model="bunker.goquantity" validation="required"
										friendly-name="GO Quantity" form-name="TenderCalenderForm">
								</div>
							</div>
							
							<div class="form-group" ng-if="vlsfoquantityCon">
								<label class="col-md-5 control-label"> VLSFO Quantity <span
									style="color: red;"> </span>
								</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="vlsfoquantity" property="bunker.vlsfoquantity" id="vlsfoquantity"
										ng-model="bunker.vlsfoquantity" validation="required"
										friendly-name="VLSFO Quantity" form-name="TenderCalenderForm">
								</div>
							</div>
							
							<div class="form-group" ng-if="lsmgoquantityCon">
								<label class="col-md-5 control-label"> LSMGO Quantity <span
									style="color: red;"> </span>
								</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="lsmgoquantity" property="bunker.lsmgoquantity" id="lsmgoquantity"
										ng-model="bunker.lsmgoquantity" validation="required"
										friendly-name="LSMGO Quantity" form-name="TenderCalenderForm">
								</div>
							</div>
							
							
						</fieldset>
						</div>
						
						<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>
							
							<div class="form-group" >
								<label class="col-md-5 control-label">Bunker Conf No</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="bunkerconfNumber"
										property="bunker.bunkerconfNumber" id="bunkerconfNumber" ng-model="bunker.bunkerconfNumber"
										friendly-name="Bunker Conf No" form-name="TenderCalenderForm" disabled style="font-size: large;">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="col-md-5 control-label"> Voyage No</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="port"
										property="bunker.voyage" id="voyage" ng-model="bunker.voyage"
										validation="required" friendly-name="Voyage"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label"> Date of Survey <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-6"
									ng-if="bunker.type !='Bunker Quantity Survey'">
									<ng-bs3-datepicker data-ng-model="bunker.surveyorDate"
										date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
										name="surveyorDate" id="surveyorDate" validation="required" />
								</div>
								<div class="col-md-6"
									ng-if="bunker.type ==='Bunker Quantity Survey'">
									<ng-bs3-datepicker data-ng-model="bunker.surveyorDate"
										date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
										name="surveyorDate" id="surveyorDate" validation="required" />
								</div>

							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Currency</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" id="currencyCode" 
										name="currencyCode" ng-model="bunker.currencyCode" friendly-name="currencyCode"
										form-name="TenderCalenderForm" placeholder="Currency" disabled>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label"> Remarks </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="remarks"
										property="bunker.remarks" id="remarks" name="remarks"
										ng-model="bunker.remarks"
										friendly-name="Remarks" form-name="TenderCalenderForm">
								</div>
							</div>
						</fieldset>
						</div>
						
						<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group" style="margin-top: 30px;">
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Port</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="port"
										property="bunker.port" id="port" ng-model="bunker.port"
										validation="required" friendly-name="Port"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label"> Surveyor <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-6" ng-if="bunker.type != null && bunker.type != ''">
									<selectivity list="supplierList" property="bunker.surveyor"
										id="surveyor" name="surveyor" ng-model="bunker.surveyor"
										validation="required" friendly-name="Surveyor"
										form-name="TenderCalenderForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label"> Invoice No </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="inv" property="bunker.inv" id="inv"
										name="inv" ng-model="bunker.inv"
										friendly-name="Invoice No"
										form-name="TenderCalenderForm" >
								</div>
							</div>							
						</fieldset>
						</div>
					</div>
					<div class="row book-widget-row">					
					<div class="col-sm-9 col-md-9 col-lg-9">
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
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class="" ng-repeat="(tIndex, filelist) in bunker.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.bunkerCode!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
											</div>											
											<!-- <div ng-if="filelist.bunkerCode==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div> -->
							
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
								ng-click="updateRateReq(TenderCalenderForm,tenderCalendar)">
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