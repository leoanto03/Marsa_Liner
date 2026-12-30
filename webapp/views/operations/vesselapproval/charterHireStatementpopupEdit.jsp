
<style>
.ngdialog-content {
	width: 100% !important
}

.ngdialog {
	z-index: 0 !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-0">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.master.location.add">PostFixures</a></li>
				<li><a>Charter Hire Statement</a></li>
				<!--      <li>
     <a>Add</a>
    </li> -->
			</ol>
		</div>
		<style>
input[type=number]::-webkit-inner-spin-button, input[type=number]::-webkit-outer-spin-button
	{
	-webkit-appearance: none;
}

input[type=number] {
	-moz-appearance: textfield;
}
</style>

		<style>
input.check-box-style {
	margin-left: 90px;
	width: 40px;
	height: 22px;
}
</style>



		<%@ taglib prefix="security"
			uri="http://www.springframework.org/security/tags"%>
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form ">
				<%-- 		<%@include file="/views/templates/panel-header-form.jsp"%>
 --%>
				<div class="panel-body">
					<form class="form-horizontal" name="TenderCalenderForm" novalidate
						method="post">
						<div class="row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label"> CH No <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm" name="srno"
												ng-model="ch.srno" validation="required"
												friendly-name="CharterNo" form-name="TenderCalenderForm">
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label"> Period(From) <span
											style="color: red;">*</span>
										</label>
										<!-- 	<div class="col-md-7">
            <ng-bs3-datepicker data-ng-model="ch.fromDate"  form-name="TenderCalenderForm"
         name="fromDate"  id="fromDate"  validation="required"
          friendly-name="From Date" />
           </div> -->
										<!--  	<div class="col-md-7">
		          				<div class="input-group input-append date">
			        			  	<input type="text" class="form-control input-sm " name="fromDate" id="txtcbPmtReverseDate"
			        			  	ng-model="ch.fromDate" placeholder='dd/mm/yyyy' 
			        			  	 form-name="CharterForm" friendly-name="From Date" />
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
		        			</div> -->

										<div class="col-md-7">
		        			<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm" ng-model="ch.fromDate" 
		        			property="ch.fromDate" id="txtcbPmtReverseDate"  />
<!-- 								<bootstrapdatetimepicker data-ng-model="ch.fromDate" -->
<!-- 									property="ch.fromDate" id="txtcbPmtReverseDate" -->
<!-- 									name="fromDate" form-name="CharterForm"></bootstrapdatetimepicker> -->
										</div>
									</div>


									<div class="form-group">
										<label class="col-md-4 control-label"> Period(To) <span
											style="color: red;">*</span>
										</label>
										<!-- 	<div class="col-md-7">
    
         <ng-bs3-datepicker data-ng-model="ch.toDate" date-format="DD/MM/YYYY HH:mm" form-name="TenderCalenderForm"
         name="toDate"  id="toDate"  validation="required"
          friendly-name="To Date" />
       				
       </div> -->
										<!--              	<div class="col-md-7">
		          				<div class="input-group input-append date">
			        			  	<input type="text" class="form-control input-sm" name="toDate" id="toDate"
			        			  	ng-model="ch.toDate" placeholder='dd/mm/yyyy'
			        			  	
			        			  	form-name="CharterForm"  friendly-name="From Date" />
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
		        			</div> -->

										<div class="col-md-7">
		        			<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm" ng-model="ch.toDate" 
		        			property="ch.toDate" id="toDate"  />
<!-- 								<bootstrapdatetimepicker data-ng-model="ch.toDate" -->
<!-- 									property="ch.toDate" id="toDate" -->
<!-- 									name="toDate" form-name="CharterForm"></bootstrapdatetimepicker> -->
										</div>
									</div>





									<div class="form-group">
										<label class="col-md-4 control-label"> Charter Amount
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												name="charterAmount" ng-model="ch.charterAmount"
												id="charterAmount" ng-keyup="calculateTotalAmount()"
												ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$"
												friendly-name="AMOUNT">
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label"> Add 
											Comm <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												name="add_comm" ng-keyup="calculateTotalAmount()"
												ng-model="ch.add_comm" id="add_comm" validation="required"
												ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$"
												friendly-name="ADDRESS">
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label"> Bunker
											(DEL/REDEL) <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												name="offhire_bunker" ng-model="ch.offhire_bunker"
												id="offhire_bunker" validation="required"
												ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$"
												ng-keyup="calculateTotalAmount()"
												friendly-name="Bunker(DEL/REDEL)">
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label"> Bunker
											Remarks <span style="color: red;"></span>
										</label>
										<div class="col-md-7">
										<textarea rows="3" cols="47" name="offhire_bunker" ng-model="ch.csBunkerRemarks"
												id="offhire_bunker_remarks"></textarea>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group" ng-if="!edit">
										<label class="col-md-4 control-label"> Communication <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												name="communication" ng-model="ch.communication"
												id="communication" ng-keyup="calculateTotalAmount()"
												ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$"
												friendly-name="Communication">
										</div>
									</div>

									<div class="form-group">
										<label class="control-label col-md-4">EVR<span
											style="color: red;">*</span></label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												name="entertainment" ng-model="ch.entertainment"
												id="entertainment" ng-keyup="calculateTotalAmount()"
												ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$"
												friendly-name="Entertainment">
										</div>

									</div>


									<div class="form-group">
										<label class="col-md-4 control-label"> Lashing <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												name="lashin" ng-model="ch.lashing" id="lashing"
												ng-keyup="calculateTotalAmount()" ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$" friendly-name="Lashing">
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label"> Comm/EVR(Lumpsum) <span
											style="color: red;"></span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm" validation="numeric_signed"
												name="csComEvr" ng-model="ch.csComEvr" id="csComEvr"
												ng-keyup="calculateTotalAmount()" ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$" friendly-name="Comm/EVR">
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label"> Comm/EVR/Lashing(Lumpsum) <span
											style="color: red;"></span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm" validation="numeric_signed"
												name="csComEvrLash" ng-model="ch.csComEvrLash" id="csComEvrLash"
												ng-keyup="calculateTotalAmount()" ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$" friendly-name="csComEvrLash">
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label"> Net Amount <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												name="netAmount" ng-model="ch.netAmount" id="netAmount"
												ng-keyup="calculateTotalAmount()" ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$" friendly-name="Net Amount">
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label"> Misc/Adjustment
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												name="miscAmount" ng-model="ch.miscAmount" id="miscAmount"
												validation="required" ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$" ng-keyup="calculateTotalAmount()"
												friendly-name="Gross Amount">
										</div>
									</div>
<!-- 									<div class="col-sm-12 col-md-6 col-lg-6"> -->
<!-- 										<fieldset> -->
											<div class="form-group">
												<label class="col-md-4 control-label"> Calculation Type <span
													style="color: red;">*</span></label>
												<div class="col-md-7">
													<div class="radio">
														<label class="i-checks"> <input type="radio"
															class="radiobox style-0" ng-model="ch.formulate"
															value="F" id="optiontype" name="optiontype"
															friendly-name="Depreciation Type" ng-click="option1()"
															checked="checked"><i></i>Option1(12/365)
														</label> <label class="i-checks"> <input type="radio"
															class="radiobox style-0" ng-model="ch.formulate"
															value="NF" id="optiontype" name="optiontype"
															friendly-name="Depreciation Type" ng-click="option2()"
															checked="checked"><i></i>Option2(30 days)
														</label>
													</div>
												</div>
											</div>
											<!-- 									<div class="form-group"> -->
											<!-- 										<label class="col-md-4 control-label"> Check <span -->
											<!-- 											style="color: red;">*</span></label> -->
											<!-- 										<div class="col-md-7"> -->
											<!-- 											<div class="radio"> -->
											<!-- 												<label class="i-checks"> <input type="radio" -->
											<!-- 													class="radiobox style-0" ng-model="ch.formulate" value="F" -->
											<!-- 													id="depreciationtype" name="depreciationtype" -->
											<!-- 													friendly-name="Depreciation Type" ng-click="Formulate()" -->
											<!-- 													checked="checked"><i></i>Formulate -->
											<!-- 												</label> <label class="i-checks"> <input type="radio" -->
											<!-- 													class="radiobox style-0" ng-model="ch.formulate" value="NF" -->
											<!-- 													id="depreciationtype" name="depreciationtype" -->
											<!-- 													friendly-name="Depreciation Type" ng-click="NonFormulate()" -->
											<!-- 													checked="checked"><i></i>Non Formulate -->
											<!-- 												</label> -->
											<!-- 											</div> -->
											<!-- 										</div> -->
											<!-- 									</div> -->

											<!--     <div class="form-group" ng-if="!isEdit">
        <label for="inputPassword" class="col-md-4 control-label">
 File Upload 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-7">
        <div class="input-group">
         <input type="file" class="form-control btn-primary" class="form-control input-sm" 
         validation="required" friendly-name="File Upload" name="excelfile"  ng-model="excelfile" 	form-name="TenderCalenderForm"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
        </div>
       </div>
       </div> -->

											<!--  <div style="    padding-left: 53%;"
										ng-repeat="(tIndex, filelist) in databank.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{databank.dbCode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div>
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
												<button class="btn btn-default input-sm" type="button" 
												ng-click="deleteuploadfiles(filelist.filename)"  data-toggle="tooltip" title="Delete file"> 
												 <i class="fa fa-trash">  </i>
											</button> 
										</div>

										

									</div> */ -->
											<div class="form-group" ng-if="!isEdit">
												<label class="col-md-4 control-label"> File Upload <span
													style="color: red;">*</span>
												</label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															form-name="TenderCalenderForm"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="form-group" ng-if="isEdit">
												<label class="col-md-4 control-label"> File Upload <span
													style="color: red;">*</span>
												</label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															form-name="TenderCalenderForm"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>

											<div style="padding-left: 53%;"
												ng-repeat="(tIndex, filelist) in ch.files">
												<a id="tbnewExport{{tIndex}}" style="display: none"
													href="filePath/{{ch.charterstmtcode}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a>
												<div ng-if="filelist.charterHireCode!=''">
													{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
														style="color: green">{{filelist.filename}}</a>
														<button class="btn btn-default input-sm" type="button"
														ng-click="deleteuploadfiles(filelist.filename)"
														data-toggle="tooltip" title="Delete file">
														<i class="fa fa-trash"></i>
													</button>
												</div>

												<div ng-if="filelist.charterHireCode==''">
													{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
													<button class="btn btn-default input-sm" type="button"
														ng-click="deleteuploadfiles(filelist.filename)"
														data-toggle="tooltip" title="Delete file">
														<i class="fa fa-trash"></i>
													</button>
												</div>

											</div>


											<!-- 
         <div class="form-group">
        <label class="col-md-4 control-label">
        Additional Amount.Vitrual
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-7">
         <selectivity list="floorList" property="locationData.locfloor" name="locfloor"
          ng-model="locationData.locfloor" form-name="locationform" validation="required"
          friendly-name="locfloor" id="locfloor"></selectivity>
        </div>
       </div> -->


										</fieldset>
									</div>
							</div>
							<fieldset>
								<legend>CHARTER EXPENSES OTHER CHARGES :</legend>

							</fieldset>

							<div class="table-responsive clear">
								<table class="table table-striped b-t b-light">
									<thead>
										<tr>
											<th colspan=1 class="width_1">Select</th>
											<th colspan=1 class="width_10 text-center">Expenses<span
												style="color: red;"> </span></th>
											<th colspan=1 class="width_10 text-center">Amount<span
												style="color: red;"> </span></th>
											<th colspan=1 class="width_25 text-center">Details for
												the Expenses<span style="color: red;"> </span>
											</th>





										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="(trIndex,row) in ch.chDtl">
											<td><label class="i-checks m-b-none"> <input
													type="checkbox" ng-model="row.select"
													id="section{{trIndex}}"><i></i></label></td>





											<td class="width_15">
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															maxlength=255 data-ng-model="row.expenses"
															name="expenses{{trIndex}}" 
															friendly-name="{{ 'Row' + $index + '(expenses)'}}" />
													</div>
												</div>
											</td>

											<td class="width_15">
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															maxlength=255 data-ng-model="row.newamount"
															name="newamount{{trIndex}}" ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$"
															ng-keyup="calculateTotalAmount()"
															friendly-name="{{ 'Row' + $index + '(newamount)'}}" />
													</div>
												</div>
											</td>



											<td class="width_15">
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															maxlength=255 data-ng-model="row.details"
															name="details{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(details)'}}" />
													</div>
												</div>
											</td>



										</tr>
									</tbody>
									<tbody ng-repeat="(trIndex, row) in cbptable.cbpTblRow">
								</table>
								<div class="padding-right-5" id="AddOrRmvebtn">
									<button ng-click="addCredRow()" class="btn btn-sm btn-info"
										tooltip="Add Row" ng-disabled="" type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button class="btn btn-sm btn-info" ng-click="addCredRow1()"
										style="display: none;" tooltip="ssssss Row" id="buttontemp"
										type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button ng-click="removeCredRow()"
										class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										<i class="fa  fa-trash-o"></i>
									</button>
								</div>
								<br> <br> <br>
							</div>
							<fieldset>
								<legend>OWNER EXPENSES OTHER CHARGES:</legend>

							</fieldset>
							<div class="table-responsive clear">
								<table class="table table-striped b-t b-light">
									<thead>
										<tr>
											<th colspan=1 class="width_1">Select</th>
											<th colspan=1 class="width_10 text-center">Expenses<span
												style="color: red;"> </span></th>
											<th colspan=1 class="width_10 text-center">Amount<span
												style="color: red;"> </span></th>
											<th colspan=1 class="width_25 text-center">Details for
												the Expenses<span style="color: red;"> </span>
											</th>

										</tr>
									</thead>
									<tbody ng-repeat="(trIndex1,row5) in ch.chDtl1">
										<tr>
											<td><label class="i-checks m-b-none"> <input
													type="checkbox" ng-model="row5.select"
													id="section{{trIndex1}}"><i></i></label></td>
											<td class="width_15">
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															maxlength=255 data-ng-model="row5.expenses"
															name="expenses{{trIndex1}}"
															friendly-name="{{ 'Row' + $index + '(expenses)'}}" />
													</div>
												</div>
											</td>
											<td class="width_15">
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															maxlength=255 data-ng-model="row5.newamount"
															name="newamount{{trIndex1}}" ng-pattern-restrict="^-?[0-9]\d*(\.\d+)?$"
															ng-keyup="calculateTotalAmount()"
															friendly-name="{{ 'Row' + $index + '(newamount)'}}" />
													</div>
												</div>
											</td>
											<td class="width_15">
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															maxlength=255 data-ng-model="row5.details"
															name="details{{trIndex1}}"
															friendly-name="{{ 'Row' + $index + '(details)'}}" />
													</div>
												</div>
											</td>

										</tr>
									</tbody>
								</table>
								<div class="padding-right-5" id="AddOrRmvebtn">
									<button ng-click="addCredRow1(trIndex1)"
										class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
										type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button class="btn btn-sm btn-info" ng-click="addCredRow1()"
										style="display: none;" tooltip="ssssss Row" id="buttontemp"
										type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button ng-click="removeCredRow1()"
										class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										<i class="fa  fa-trash-o"></i>
									</button>
								</div>
								<br> <br> <br>
							</div>
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!isEdit"
											class="btn btn-success"
											ng-click="save(TenderCalenderForm,tenderCalendar)">
											<i class="fa fa-save"></i> Save

										</button>
										<button class="btn btn-success" type="button" ng-if="isEdit"
											class="btn btn-success"
											ng-click="update(TenderCalenderForm,tenderCalendar)">
											<i class="fa fa-save"></i> Update
										</button>
										<!-- 	<button class="btn btn-info" type="button"
								data-ng-click="reset(chForm)">
								<i class="fa fa-undo"></i> Reset
							</button> -->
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






	</div>
</div>