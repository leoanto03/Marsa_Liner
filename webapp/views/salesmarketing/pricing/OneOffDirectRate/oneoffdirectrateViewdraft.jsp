<style>
#drop_zone {
	border: 2px dashed #bbb;
	-moz-border-radius: 5px;
	-webkit-border-radius: 5px;
	border-radius: 0px;
	padding: 0px;
	text-align: center;
	font: 20pt bold 'Vollkorn';
	color: #bbb;
}

#drop_zone:hover {
	border: 2px dashed #666666;
	color: #666666;
}

.thumb {
	height: 10px;
	border: 1px solid #000;
	margin: 10px 5px 0 0;
}

#progress_bar {
	margin: 5px 0;
	padding: 1px;
	border: 1px solid #000;
	font-size: 5px;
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
	max-height: 50px;
	overflow-y: auto;
	overflow-x: hidden;
}

#byte_range {
	margin-top: 5px;
}
</style>
<html>

<head>
<script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
<script src="js/app/general/directives/smartCkEditor.js"></script>
<script>
    CKEDITOR.replace('editor1');
    //CKEDITOR.replace( 'editor2' );
</script>
</head>

<body>
	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">

			<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
			<div class="panel-body">
				<form name="oneOffDirectForm" class="form-horizontal" novalidate>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="col-sm-6 col-md-6 col-lg-6">
									<div class="form-group">
										<label class="col-md-3 control-label">Customer<span
											style="color: red;">*</span></label>
										<div class="col-md-5">
											<selectivity list="mloList" property="oneOff.customerName"
												validation="required" id="customerName"
												ng-model="oneOff.customerName" form-name="oneOffDirectForm"
												name="customerName" friendly-name="customerName"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Customer
											Category</label>
										<div class="col-md-5">


											<selectivity list="custCategoryList"
												property="oneOff.custCategory" id="custCategory"
												ng-model="oneOff.custCategory" disabled="true"></selectivity>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">POL Iso Code</label>
										<div class="col-md-5">

											<selectivity list="polisoList" property="oneOff.poliso"
												id="poliso_id" ng-model="oneOff.poliso"></selectivity>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label"> POL <span
											style="color: red;">*</span></label>
										<div class="col-md-5">
											<selectivity list="polList" property="oneOff.pol" id="pol"
												validation="required" ng-model="oneOff.pol" name="pol"
												friendly-name="pol" form-name="oneOffDirectForm"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">POD Iso Code</label>
										<div class="col-md-5">

											<selectivity list="podisoList" property="oneOff.podiso"
												id="podiso_id" ng-model="oneOff.podiso"></selectivity>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label"> POD<span
											style="color: red;">*</span>
										</label>
										<div class="col-md-5">
											<selectivity list="podList" property="oneOff.pod" id="pod"
												validation="required" ng-model="oneOff.pod" name="pod"
												friendly-name="pod" form-name="oneOffDirectForm"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Type</label>
										<div class="col-md-5">

											<selectivity list="typeList" property="oneOff.type" id="type"
												ng-model="oneOff.type"></selectivity>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label"> Expected Volume
											in Tues <span style="color: red;">*</span>
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm" name="vTues"
												validation="required" ng-model="oneOff.vTues"
												friendly-name="Volume in Tues">
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Container Size <span
											style="color: red;">*</span></label>
										<div class="col-md-5">

											<selectivity list="containerSizeList"
												property="oneOff.conSize" validation="required" id="conSize"
												ng-model="oneOff.conSize" name="conSizeName"
												form-name="oneOffDirectForm" friendly-name="Container Size"></selectivity>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Laden Type <span
											style="color: red;">*</span></label>
										<div class="col-md-5">

											<selectivity list="ladenTypeList" property="oneOff.ladenType"
												validation="required" id="ladenType"
												ng-model="oneOff.ladenType" name="ladenTypeName"
												form-name="oneOffDirectForm" friendly-name="Laden Type"></selectivity>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Container Type</label>
										<div class="col-md-5">

											<selectivity list="containerTypeList"
												property="oneOff.conType" id="conType"
												ng-model="oneOff.conType" name="conTypeName"
												form-name="oneOffDirectForm" friendly-name="Container Type"></selectivity>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Shipment</label>
										<div class="col-md-5">

											<selectivity list="termsofshipmentList"
												property="oneOff.shipment" id="shipment"
												ng-model="oneOff.shipment"></selectivity>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Vessel</label>
										<div class="col-md-5">
											<selectivity list="vesselList" property="oneOff.vessel"
												id="vessel" ng-model="oneOff.vessel" name="vessel"
												friendly-name="Vessel"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Voyage<span
											style="color: red;">*</span></label>
										<div class="col-md-5">
											<selectivity list="voyageList" property="oneOff.voyage"
												validation="required" id="voyage" ng-model="oneOff.voyage"
												name="voyage" form-name="oneOffDirectForm"
												friendly-name="Voyage"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label"
											style="margin-left: -61px;">Service</label>
										<div class="col-md-8">
											<label class="control-label">{{oneOff.service}}</label>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label"
											style="margin-left: -61px;">Activity</label>
										<div class="col-md-8">
											<label class="control-label">{{oneOff.activity}}</label>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Sailing Date<span
											style="color: red;">*</span></label>
										<div class="col-md-5">
											<ng-bs3-datepicker data-ng-model="oneOff.sailingDate"
												date-format="DD/MM/YYYY" form-name="oneOffDirectForm"
												name="sailingDate" id="sailingDate" validation="required"
												friendly-name="sailing Date" />
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-3 control-label">Vessel
											Utilization</label>
										<div class="col-md-5">

											<input type="text" class="form-control input-sm"
												name="utilization" ng-model="oneOff.utilization"
												friendly-name="Vessel Utilization">

										</div>
									</div>
									<div class="form-group">
										<label class="col-md-3 control-label">File Upload </label>
										<div class="col-md-5">
											<div class="example">
												<input type="file" style="width: 0px; height: 0%;"
													id="files1" name="files1[]" multiple />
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
									<div class="col-md-12"
										style="margin-left: 60%; margin-top: -2%;">
										<div class=" " ng-repeat="($index,filelist) in oneOff.files">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="reportFile/ONEOFFDIRECTRATE/{{oneOff.odrId}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} ) <a
												href="reportFile/ONEOFFDIRECTRATE/{{oneOff.odrId}}/{{filelist.filename}}"
												download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
											<!-- <button class="btn btn-default input-sm" type="button"
								ng-click="deleteuploadfiles(filelist.filename)"
								data-toggle="tooltip" title="Delete file">
								<i class="fa fa-trash"></i>
								</button> -->

										</div>
									</div>
								</div>

								<div class="col-sm-6 col-md-6 col-lg-6">

									<div class="form-group">
										<div class="col-md-10">
											<!-- <div class="radio radio-inline" style="padding-left: 0px;">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" name="recptpaymnt"
													ng_model="oneOff.status" value="M">
													<i></i> Manual
												</label>
											</div> -->
											<div class="radio  radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" name="recptpaymnt"
													ng_model="oneOff.status" value="S" checked="checked"
													name="gear"> <i></i> System
												</label>
											</div>
										</div>

										<!-- <label class="col-md-2 control-label"> Mail Content<span style="color: red;">*</span> </label> -->
										<div ng-show="oneOff.status=='S'">
											<div class="col-md-10">
												<div class="btn-toolbar" data-role="editor-option"
													data-target="#editor">
													<textarea cols="100" id="editor1" name="editor1" rows="20"
														data-ng-model="oneOff.mailcontent"
														data-message-id="mailcontent" disabled="true"></textarea>
													<br>
												</div>
											</div>
										</div>

										<!-- <div ng-show="oneOff.status=='M'">
		        				<div class="col-md-10" >
		        					<div class="btn-toolbar" data-role="editor-option" data-target="#editor">
				                			<textarea cols="100" id="editor2" name="editor2" rows="20" data-ng-model="oneOff.mailcontent" data-message-id="content"></textarea>
				                			<br>			
									</div>
									
		        				</div>
		        				</div> -->
									</div>

									<div class="form-group">
										<label class="control-label col-md-1"
											style="margin-top: -5px;">Remarks</label>
										<div class="col-md-9" style="margin-top: -15px;">
											<textarea data-ng-model="oneOff.remarks" id="remarks"
												name="Remarks"
												class="form-control custom-scroll width_100 textareath"
												validation="required" form-name="oneOffDirectForm" rows="2"
												maxlength="200" friendly-name="Remarks">
			            </textarea>
										</div>
									</div>

								</div>

							</fieldset>

						</div>


					</div>


					<div class="table-responsive"
						style="border: 0px solid Red; min-height: 208px;">
						<table class="table table-striped b-t b-light">
							<thead>
								<tr>
									<th colspan=1 class="width_1 text-center"></th>
									<th colspan=1 class="width_13 text-center">Type</th>

									<th colspan=1 class=" width_10 text-center"
										ng-if="(oneOff.ladenType != 'LADEN' && oneOff.conSize != '20' && oneOff.ladenType != 'EMPTY' && oneOff.conSize != '40') ||  oneOff.conSize == 'TEU'">Slot
										Rate</th>
									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.ladenType == 'LADEN' && oneOff.conSize == '20'">Slot
										Rate-Laden/20'</th>
									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.ladenType != 'LADEN' && oneOff.conSize == '20'">Slot
										Rate-Empty/20'</th>

									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.ladenType == 'LADEN' && oneOff.conSize == '40'">Slot
										Rate-Laden/40'</th>
									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.ladenType != 'LADEN' && oneOff.conSize == '40'">Slot
										Rate-Empty/40'</th>

									<th colspan=1 class=" width_10 text-center"
										ng-if="(oneOff.ladenType != 'LADEN' && oneOff.conSize != '20' && oneOff.ladenType != 'EMPTY' && oneOff.conSize != '40') ||  oneOff.conSize == 'TEU'">EWRI</th>
									<th colspan=1 class="width_10 text-center"
										ng-if="oneOff.ladenType == 'LADEN' && oneOff.conSize == '20'">EWRI-Laden/20'</th>
									<th colspan=1 class="width_10 text-center"
										ng-if="oneOff.ladenType != 'LADEN' && oneOff.conSize == '20'">EWRI-Empty/20'</th>

									<th colspan=1 class="width_10 text-center"
										ng-if="oneOff.ladenType == 'LADEN' && oneOff.conSize == '40'">EWRI-Laden/40'</th>
									<th colspan=1 class="width_10 text-center"
										ng-if="oneOff.ladenType != 'LADEN' && oneOff.conSize == '40'">EWRI-Empty/40'</th>

									<th colspan=1 class=" width_10 text-center"
										ng-if="(oneOff.ladenType != 'LADEN' && oneOff.conSize != '20' && oneOff.ladenType != 'EMPTY' && oneOff.conSize != '40') ||  oneOff.conSize == 'TEU'">BAF</th>
									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.ladenType == 'LADEN' && oneOff.conSize == '20'">BAF-Laden/20'</th>
									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.ladenType != 'LADEN' && oneOff.conSize == '20'">BAF-Empty/20'</th>

									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.ladenType == 'LADEN' && oneOff.conSize == '40'">BAF-Laden/40'</th>
									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.ladenType != 'LADEN' && oneOff.conSize == '40'">BAF-Empty/40'</th>

									<th colspan=1 class=" width_10 text-center">TOTAL</th>
									
									<th colspan=1 class=" width_10 text-center"
									ng-if="oneOff.conType ==''">IMCO/REEFER/GP/TANK/FLEXI</th>
									
									<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.conType == 'IMCO'">IMCO</th>

                                       <th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.conType == 'REEFER'">REEFER</th>
										
										<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.conType == 'GP'">GP</th>
										
										
										<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.conType == 'TANK'">TANK</th>
										
										<th colspan=1 class=" width_10 text-center"
										ng-if="oneOff.conType == 'FLEXI'">FLEXI</th>

								</tr>
							</thead>
							<tr>
							<tbody ng-repeat="(trIndex, row) in oneOff.oneOffDetail"
								ng-controller="oneOffDtlCtrl">

								<tr>
									<td>
										<div class="sticky-col first-col">
											<b
												data-ng-if="oneOffDetail.original==false && oneOffDetail.copy==true "></b><span
												data-ng-if="(oneOffDetail.original==true || oneOffDetail.original!=false) && row.rateType=='Requested Rate(One Off)'  "
												class="ng-scope"><i
												data-ng-class="!objCorrection.isSubList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
												data-ng-click="loadSubList($index,oneOff.oneOffDetail)"
												class="glyphicon glyphicon-plus"></i></span>
										</div>

										<div class="sticky-col first-col">
											<b
												data-ng-if="oneOffDetail.original==false && oneOffDetail.copy==true "></b><span
												data-ng-if="(oneOffDetail.original==true || oneOffDetail.original!=false) && row.rateType=='Rate to be Offered'  "
												class="ng-scope"><i
												data-ng-class="!objCorrection.isSubList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
												data-ng-click="loadSubList1($index,oneOff.oneOffDetail)"
												class="glyphicon glyphicon-plus"></i></span>
										</div>
									</td>
									<td>
										<div class="row" style="border: 0px solid red">
											<input type="text" class="form-control input-sm"
												id="rateType{{trIndex}}" name="rateType{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(Rate Type)'}}"
												data-ng-model="row.rateType" disabled="true">
										</div>

									</td>

									<td>
										<div class="row">
											<div class="col-xs-12">
												<!-- <selectivity list="isoStandardList" property="row.grade" id="txtGrade"></selectivity> -->
												<input type="text" class="form-control input-sm"
													id="slotRate{{trIndex}}" name="slotRate{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Slot Rate)'}}"
													data-ng-model="row.slotRate"
													ng-change="changeSlotRate(row.slotRate,trIndex)">
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="text-right form-control input-sm"
													id="ewri{{trIndex}}" name="ewri{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Ewri)'}}"
													data-ng-model="row.ewri"
													ng-change="changeEwriRate(row.ewri,trIndex)">
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12" style="border: 0px solid red">
												<input type="text" class="text-right form-control input-sm"
													id="baf{{trIndex}}" name="baf{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Baf)'}}"
													data-ng-model="row.baf"
													ng-change="changeBafRate(row.baf,trIndex)">
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12" style="border: 0px solid red">
												<input type="text" class="text-right form-control input-sm"
													id="total{{trIndex}}" name="total{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Total)'}}"
													data-ng-model="row.total" />
											</div>
										</div>
									</td>
									
									<td>
										<div class="row">
											<div class="col-xs-12" style="border: 0px solid red">
												<input type="text" class="text-right form-control input-sm"
													id="conttypevalue{{trIndex}}" name="conttypevalue{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '()'}}"
													data-ng-model="row.conttypevalue"
													ng-change="changecontRate(row.conttypevalue,trIndex)" maxlength="20"
											ng-pattern-restrict="^[0-9\.-]+$">
											</div>
										</div>
									</td>
									
								</tr>
							</tbody>
						</table>

					</div>

					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<!-- <button class="btn btn-success" type="button" ng-if="!edit"
								ng-click="save(oneOffDirectForm,oneOff)">
								<i class="fa fa-save"></i> Save
							</button> -->

								<button class="btn btn-success" type="button"
									ng-if="oneOff.statusdraft!='A'&&oneOff.statusdraft!='R'"
									ng-click="updateapprovedraft(oneOffDirectForm,oneOff)">
									<i class="fa fa-save"></i> Update and Approve Draft
								</button>
								<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
								<button class="btn btn-danger"
									ng-click="rejectdraft(oneOffDirectForm,oneOff)"
									ng-if="oneOff.statusdraft!='A'&&oneOff.statusdraft!='R'"
									type="button">
									<i class="fa fa-save"></i> Reject
								</button>
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</body>

</html>
