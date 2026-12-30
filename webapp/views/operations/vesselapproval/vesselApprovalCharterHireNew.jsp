<div class="panel-body" ng-controller="chTabCtrl">
	<form novalidate name="charterHireForm" method="POST"
		class="form-horizontal">

		<!--   <tabset justified="true" class="tab-container"> 
    <tab ng-repeat="(trIndex, row)  in charterHireHDRDynamicBean.charterHirDynObj" id="SubTab{{trIndex+1}}" >
	    <tab-heading>
	   	{{row.title}}<i class="glyphicon glyphicon-remove-sign" ng-click="removeTab(trIndex)"></i>
	    </tab-heading>
     <div class="subrow-tab-content" id="subrow-tab-content{{trIndex+1}}" ng-controller="chTabCtrl">    -->
		<div class="row book-widget-row" id="subRow{{trIndex+1}}">
			<input type="text"
				class=" form-control width_15 b-none bold m-n-auto text-center input-sm"
				ng-model="row.tabNo" value="{{row.tabNo}}" ng-disabled="true" />
			<div class="col-lg-12">
				<fieldset>
					<div class="col-lg-6">

						<div class="form-group">
							<label class="col-md-4 control-label">Charter Hire Code</label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-model="row.charterHireCode" name="Charter Hire Code"
									readonly />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Vessel Name<span
								class="red">*</span></label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-model="vesselMasterBean.vesselName" name="vessel Name"
									friendly-name="Vessel Name" validation="required" readonly />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Charterer Name <span
								class="red">*</span></label>
							<div class="col-md-5 inputGroupContainer">
								<div class="input-group">
									<input type="text" class="form-control input-sm"
										id="txtChartererCode{{trIndex+1}}" name="ChartererName"
										data-ng-model="row.chartererCode" typeahead-min-length='1'
										typeahead="ac.id as ac.text for ac in charterNameList| filter:$viewValue |limitTo:10"
										typeahead-input-formatter="fetchSelectedDynamicCharterhireName($model,row)"
										friendly-name="{{ 'Tab ' + ($index+1) + '(Charterer Name)'}}"
										validation="required" /> <span
										class="input-group-addon add-on input-sm"
										ng-click="addDynamicCharterHireName(row.chartererCode,row)">
										<span class="fa fa-plus"></span>
									</span>
								</div>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Currency<span
								class="red">*</span></label>
							<div class="col-md-5">
								<selectivity list="currencyList" property="row.currencyCode"
									ng-model="row.currencyCode"
									friendly-name="{{ 'Tab ' + ($index+1) + '(Currency)'}}"
									name="Currency" form-name="charterHireForm"
									validation="required"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Charter
								Period(Min) <span class="red">*</span>
							</label>
							<div class="col-md-5">
								<select class="input-md  width_48"
									ng-model="row.charterPeriodMinType" validation="required"
									friendly-name="{{ 'Tab ' + ($index+1) + '(Charter Period Min Type)'}}"
									name="charterPeriodMinType"
									ng-options="periodType.id as periodType.text for periodType in periodTypes"
									ng-change="changeMin(row.charterPeriodMinType)">
								</select>
								<!--  <select class="input-md width_48"
									ng-model="row.charterPeriodMinCount" validation="required"
									friendly-name="{{ 'Tab ' + ($index+1) + '(Charter Period Min Count)'}}"
									name="charterPeriodMinCount"
									ng-options="minValue as minValue for minValue in minValues">
								</select>-->
								<input type="text" class="input-md width_48"
									data-ng-model="row.charterPeriodMinCount" allow-only-numbers>

							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Charter
								Period(Max) <span class="red">*</span>
							</label>
							<div class="col-md-5">
								<select class="input-md  width_48"
									ng-model="row.charterPeriodMaxType" validation="required"
									friendly-name="{{ 'Tab ' + ($index+1) + '(Charter Period Max Type)'}}"
									name="charterPeriodMaxType"
									ng-options="periodType.id as periodType.text for periodType in periodTypes"
									ng-change="changeMax(row.charterPeriodMaxType)">
								</select> <select class="input-md width_48"
									ng-model="row.charterPeriodMaxCount" validation="required"
									friendly-name="{{ 'Tab ' + ($index+1) + '(Charter Period Max Count)'}}"
									name="charterPeriodMaxCount"
									ng-options="minValue as minValue for minValue in maxValues">
								</select>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Off Hire Date </label>
							<div class="col-md-5">
								<!-- <ng-bs3-datepicker data-ng-model="row.offHireDate" name="offHireDate" /> -->
								<bootstrapdatetimepicker data-ng-model="row.offHireDate"
									property="row.offHireDate" name="offHireDate"
									id="offHireDate{{trIndex+1}}"></bootstrapdatetimepicker>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Off Hire HFO Qty </label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									name="offHireHfoQty" ng-model="row.offHireHfoQty"
									friendly-name="{{ 'Tab ' + ($index+1) + '(Off Hire HFO Qty)'}}"
									ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" validation="numeric"
									placeholder="0.00">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Off Hire MGO Qty </label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									name="offHireMgoQty" ng-model="row.offHireMgoQty"
									friendly-name="Off Hire MGO Qty" validation="numeric"
									ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" placeholder="0.00">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Off Hire HFO Price
							</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									name="offHireHfoPrice" ng-model="row.offHireHfoPrice"
									friendly-name="Off Hire HFO Qty" validation="numeric"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" placeholder="0.00">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Off Hire MGO Price
							</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									name="offHireMgoPrice" ng-model="row.offHireMgoPrice"
									friendly-name="Off Hire MGO Price" validation="numeric"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" placeholder="0.00">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Communication</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									name="communication" ng-model="row.communication"
									placeholder="0.00" friendly-name="Communication"
									validation="numeric">
							</div>
						</div>

					</div>
					<div class="col-lg-6">
						<div class="form-group">
							<label class="col-md-4 control-label"></label> <label
								class="control-label col-md-offset-1 "></label>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Vessel Owner <span
								class="red">*</span>
							</label>
							<div class="col-md-5">
							
<selectivity list="ownerList" ng-model="vesselMasterBean.owner" property="vesselMasterBean.owner" id="Owner" name="Owner"
validation="required" friendly-name="Owner" object = "Owner" disabled="true"></selectivity>
								
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Exchange Rate <span
								class="red">*</span>
							</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									name="exchangeRate" friendly-name="Exchange Rate"
									validation="required" ng-model="row.exchangeRate" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> On Hire Date </label>
							<!-- <div class="col-md-5" ng-if="charterHireHDRDynamicBean.charterHirDynObj[$index].lCharterHireStmtBean.length > 0">
								<label>{{row.onHireDate}} 
									</label>
							</div> -->
							<!-- <div class="col-md-5" ng-if="charterHireHDRDynamicBean.charterHirDynObj[$index].lCharterHireStmtBean.length == 0">
								<bootstrapdatetimepicker data-ng-model="row.onHireDate"
									property="row.onHireDate" id="onHireDate{{trIndex+1}}"
									name="onHireDate" form-name="charterHireForm"></bootstrapdatetimepicker>
							</div> -->
							<div class="col-md-5">
								<bootstrapdatetimepicker data-ng-model="row.onHireDate"
									property="row.onHireDate" id="onHireDate{{trIndex+1}}"
									name="onHireDate" form-name="charterHireForm"></bootstrapdatetimepicker>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Laycan Date <span
								class="red">*</span></label>
							<div class="col-md-5">
								<bootstrapdatetimepicker property="row.laycanDate"
									id="laycanDate{{trIndex+1}}" name="laycanDate"
									ng-model="row.laycanDate" friendly-name="Laycan Date"
									validation="required" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> On Hire HFO Qty </label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									ng-model="row.onHireHfoQty" name="onHireHfoQty"
									friendly-name="On Hire HFO Qty" validation="numeric"
									ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" placeholder="0.00">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> On Hire MGO Qty </label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									ng-model="row.onHireMgoQty" name="onHireMgoQty"
									friendly-name="On Hire MGO Qty" validation="numeric"
									ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" placeholder="0.00">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> On Hire HFO Price
							</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									ng-model="row.onHireHfoPrice" name="onHireHfoPrice"
									friendly-name="On Hire HFO Price" validation="numeric"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" placeholder="0.00">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> On Hire MGO Price
							</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									ng-model="row.onHireMgoPrice" name="onHireMGoPrice"
									friendly-name="On HireMGO Price" validation="numeric"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" placeholder="0.00">
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label"> Add Comm </label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									name="addCommBox" ng-model="row.addCommBox"
									friendly-name="Add Commission" validation="numeric"
									ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" placeholder="0.00">
							</div>
						</div>

						<!-- 	<div class="form-group">
							<label class="col-md-4 control-label"> Add Comm 2.5 % <span
								class="red">*</span>
							</label>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" name="addComm"
									friendly-name="Add Comm" value="YES" ng-model="row.addComm"
									validation="required"> <i></i> YES
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" name="addComm"
									friendly-name="Add Comm" value="NO" ng-model="row.addComm"
									validation="required"> <i></i> NO
								</label>
							</div>
						</div> -->

						<!-- 	<div id="charterTermsValidates">
							<div class="form-group">
								<label class="col-md-4 control-label"> Charter From Date
								</label>
						 
								<div class="col-md-5">
									<bootstrapdatetimepicker
										ng-model="row.charterFromDate"
 										property="row.charterFromDate" id="charterFromDate{{trIndex+1}}"
										name="charterFromDate"  form-name="charterHireForm" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Charter To Date </label>
								<div class="col-md-5">
									 
										<bootstrapdatetimepicker
										ng-model="row.charterToDate"
 										property="row.charterToDate" id="charterToDate{{trIndex+1}}"
										name="charterToDate"  form-name="charterHireForm" />
								</div>
							</div> -->



						<div class="form-group">
							<label class="col-md-4 control-label"> </label>
							<div class="col-md-5">
								<button id="exportXl" type="button"
									class="btn btn-primary btn-m"
									ng-click="exportVesselCharterSoa(row.charterHireCode)">Export
									Vessel Charter SOA</button>
								<a id="tbExcelExport" style="display: none"
									href={{CharterHire.filePath}} download={{CharterHire.fileName}}></a>
							</div>
						</div>

						<!-- <div class="form-group">
								<label class="col-md-4 control-label"> </label>
								<div class="col-md-5">
									<button id="exportXl" type="button"
										class="btn btn-primary btn-m"
										ng-click="executeCharterSoa(row)">Run SOA</button>
									 
								</div>
							</div> -->

					</div>
				</fieldset>
			</div>
		</div>
		<div id="exportPdfContent">
			<table class="table table-striped b-t b-light">
				<thead>
					<tr style="background-color: #eee;">
						<th class="text-center padding-both-side-2" style="width: 180px;">From
							Date</th>
						<th class="text-center padding-both-side-2" style="width: 180px;">To
							Date</th>
						<th class="text-center padding-both-side-2">Charter Hire
							Amount</th>
						<th class="text-center padding-both-side-2">Add Comm.</th>
						<!-- 						<th class="text-center padding-both-side-2">JV Charter Hire -->
						<!-- 							Amount</th> -->
						<!-- <th class="text-center padding-both-side-2">Cevll</th> -->
						<th class="text-center padding-both-side-2">Communication</th>
						<th class="text-center padding-both-side-2">E/V/R</th>
						<!-- 						<th class="text-center padding-both-side-2">Victualing</th> -->
						<th class="text-center padding-both-side-2">Lashing</th>
						<th class="text-center padding-both-side-2">Comm./EVR</th>
						<th class="text-center padding-both-side-2">Comm./EVR/Lashing</th>
						<th class="text-center padding-both-side-2">Others</th>
						<!-- <th class="text-center padding-both-side-2">Owners Expenses</th>
		      <th class="text-center padding-both-side-2">CEV/LL</th> -->
						<th class="text-center">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr
						ng-repeat="chaterHireDTLBean in row.lChaterHireDTLBean| filter:filterDeletedDtl ">
						<td>
							<!-- <ng-bs3-datepicker data-ng-model="chaterHireDTLBean.fromDate" dateFormat="DD/MM/YYYY hh:mm" /> -->
							<!-- 	<bootstrapdatetimepicker
								data-ng-model="chaterHireDTLBean.fromDate"
								property="chaterHireDTLBean.fromDate"
								name="chaterHireDTLBean.fromDate" id="fromDate{{$index}}" /> -->
							<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm"
								ng-model="chaterHireDTLBean.fromDate"
								property="chaterHireDTLBean.fromDate" id="fromDate{{$index}}" />
						</td>
						<td class="padding-both-side-2">
							<!-- <bootstrapdatetimepicker data-ng-model="chaterHireDTLBean.toDate"
								property="chaterHireDTLBean.toDate"
								name="chaterHireDTLBean.toDate" id="toDate{{$index}}" /> --> <ng-bs3-datepicker
								date-format="DD/MM/YYYY HH:mm"
								ng-model="chaterHireDTLBean.toDate"
								property="chaterHireDTLBean.toDate" id="toDate{{$index}}" />
						</td>
						<td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"
							ng-model="chaterHireDTLBean.charterHireAmount"
							name="charterHireAmount" friendly-name="Charter Hire Amount"
							ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							validation="required|numeric"></td>
						<td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"
							ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							ng-model="chaterHireDTLBean.addComm" name="addComm"
							friendly-name="Add Comm" validation="required|numeric"></td>
						<!-- 						<td class="padding-both-side-2"><input type="text" -->
						<!-- 							class="text-right form-control input-sm" placeholder="0.00"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" -->
						<!-- 							ng-model="chaterHireDTLBean.jvCharterHireAmount" -->
						<!-- 							name="jvCharterHireAmount" friendly-name="JV Charter Hire Amount" -->
						<!-- 							validation="required|numeric"></td> -->
						<!-- <td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							ng-model="chaterHireDTLBean.cevll" name="cevll"
							friendly-name="Cevll" validation="required|numeric"></td> -->
						<td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"
							ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							ng-model="chaterHireDTLBean.communication" name="communication"
							friendly-name="Cevll" validation="required|numeric"></td>
						<td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"
							ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							ng-model="chaterHireDTLBean.entertainment" name="entertainment"
							friendly-name="Cevll" validation="required|numeric"></td>
						<!-- 							<td class="padding-both-side-2"><input type="text" -->
						<!-- 							class="text-right form-control input-sm" placeholder="0.00"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" -->
						<!-- 							ng-model="chaterHireDTLBean.victualing" name="victualing" -->
						<!-- 							friendly-name="Cevll" validation="required|numeric"></td> -->
						<td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"
							ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							ng-model="chaterHireDTLBean.lashing" name="lashing"
							friendly-name="Cevll" validation="required|numeric"></td>
						<td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"
							ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							ng-model="chaterHireDTLBean.comEvr" name="comevr"
							friendly-name="comevr" validation="required|numeric"></td>
						<td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"
							ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							ng-model="chaterHireDTLBean.comEvrLash" name="comevrlash"
							friendly-name="comevrlash" validation="required|numeric"></td>
						<td class="padding-both-side-2"><input type="text"
							class="text-right form-control input-sm" placeholder="0.00"
							ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
							ng-model="chaterHireDTLBean.others" name="others"
							friendly-name="Cevll" validation="required|numeric"></td>

						<td class="td-actions text-center"><span
							style="display: inline-block; margin: 2px;"> <i
								class="fa  fa-trash-o text-danger text"
								data-ng-click="delCHDtlRow(chaterHireDTLBean)"></i>
						</span> <span style="display: inline-block; margin: 2px;"> <i
								class="fa fa-envelope" alt="Approve"
								data-ng-click="approveMailToBilling(row,chaterHireDTLBean,$index)"></i>
						</span></td>
					</tr>
				</tbody>
			</table>
			<button ng-click="addCHDtlRow()" class="btn btn-primary"
				type="button">
				<i class="fa fa-plus"></i> Add Row
			</button>
		</div>
		<div class="row">

			<div class="form-group">
				<label class="col-md-4 control-label"> Bunker Remarks <span
					class="red">*</span>
				</label>
				<div class="col-md-5">
					<textarea rows="3" cols="43" name="bunkerRemarks"
						friendly-name="Bunker Details" validation="required"
						ng-model="row.bunkerRemarks"></textarea>
				</div>
			</div>
			<div class="form-group">
				<label class="col-md-4 control-label"> Owner Bank Details <span
					class="red">*</span>
				</label>
				<div class="col-md-5">
					<textarea rows="3" cols="43" name="OwnerBankDetails"
						friendly-name="Owner Bank Details" validation="required"
						ng-model="row.ownerBankDetails"></textarea>
				</div>
			</div>
			<div class="form-group">
				<label class="col-md-4 control-label"> General Remarks <span
					class="red">*</span>
				</label>
				<div class="col-md-5">
					<textarea rows="3" cols="43" name="GeneralRemarks"
						friendly-name="General Remarks" validation="required"
						ng-model="row.generalRemarks"></textarea>
				</div>
			</div>
		</div>
		<!-- </div> /subrow-tab-content
        </tab>
  </tabset> -->
		<!-- <div class="tab-container tabbable ng-isolate-scope" justified="true" id="dynamicCharterTab">
  		<button class="btn btn-info" type="submit" ng-click="addNewCharterTab(charterHireForm)">
	      <i class="fa fa-plus"></i>Add
	     </button>
  		<ul class="nav nav-tabs nav-justified dynatabs">
			<li ng-class="{active: active, disabled: disabled}" class="ng-isolate-scope active">
		  		<a ng-click="select()" class="ng-binding">CH 1</a>
			</li>
	   	</ul>	   	
	   	<div class="tab-content">
	   	<div class="tab-pane ng-scope active">
	   
	   	 
			</div> /tab-pane
	   	</div> /tab-content
  	</div> -->
		<!-- <tabset justified="true" class="tab-container" id="dynamicCharterTab">		 
	   <tab class="dynatabs" heading="CH 1"> 
		 
	   </tab>
   </tabset> -->

		<div class="row">
			<div class="col-md-12" id="draft"></div>
		</div>



		<div class="form-actions">
			<div class="row">
				<div class="col-md-12" id="draft">
					<button class="btn btn-info" type="submit"
						ng-click="saveCharterHire(charterHireForm)">
						<i class="fa fa-save"></i> Save
					</button>
					<button class="btn btn-danger"
						ng-click="redirectToState('app.operations.charterhirestatement.list')"
						type="button">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>
	</form>
</div>