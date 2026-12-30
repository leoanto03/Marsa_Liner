<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="agencyTariffAddForm" role="form">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<label class="col-md-6 control-label"> Name of the Agent
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="agentNameList"
										property="AgencyTariffData.agentId" id="agentId" object="Temp"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-6 control-label"> Port <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">

									<selectivity list="polList" property="AgencyTariffData.pol"
										id="pol"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Managing Office /
									Principal <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="principalList"
										property="AgencyTariffData.principal" id="principal"
										object="objPrincipal"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Agreement Period
								</label>
								<div class="col-md-5 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agreePeriod" value="d"
											id="definite" name="Agreement Definite"
											ng-click="viewAgreementType()" /> <i></i> Definite
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agreePeriod" value="i"
											id="indefinite" name="Agreement InDefinite"
											ng-click=viewAgreementType() /> <i></i> Indefinite
										</label>
									</div>
								</div>
							</div>
							<div class="form-group" id="todate" style="display: none;">
								<label class="col-md-6 control-label"> To Date <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="AgencyTariffData.toDate" placeholder="dd/mm/yyyy"
											id="toDate" value="{{AgencyTariffData.toDate}}" /> <span
											class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label">Notice Period <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<div class="col-sm-5">
										<input type="text" class="form-control input-sm"
											name="Notice Period" ng-model="AgencyTariffData.noticePeriod"
											validator="required" valid-method="submit"
											message-id="noticePeriod">
									</div>
									<div class="col-md-7">
										<select class="form-control input-sm"
											name="Notice Period Type"
											ng-model="AgencyTariffData.noticePeriodType"
											message-id="noticePeriodType">
											<option value="" selected="selected">--Select--</option>
											<option value="D">Days</option>
											<option value="M">Months</option>
										</select>
									</div>
								</div>
							</div>
							<!-- ADDED BY SUNDAR -->
							<div class="form-group">
								<label class="col-md-6 control-label"> Transhipment
									Currency <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="transhipmentCurrencyList"
										property="AgencyTariffData.transhipmentCurrency"
										id="transhipmentCurrency"></selectivity>
								</div>
							</div>

							<!-- ADDED BY Mohamed -->
					<!--	<div class="form-group">
								<label class="col-md-6 control-label">File Upload<span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<div class="input-group">
										<input type="file" class="form-control input-sm"
											friendly-name="File Upload" name="excelfile"
											ng-model="excelfile" form-name="agencyTariffAddForm"
											onchange="angular.element(this).scope().uploadFile(this)" />

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-disabled="AgencyTariffData.addblock"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File" form-name="agencyTariffAddForm">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>
								</div>
							</div>
							
							<div class="form-group">
							<label class="col-md-6 control-label"></label>

							<div class="col-md-5">
									<div class="input-group">
								<div class=""
									ng-repeat="(tIndex, filelist) in AgencyTariffData.files">
									<a id="tbnewExport{{tIndex}}" style="display: none"
										href="quotationfilePath/{{AgencyTariffData.agencyTariffId}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a>
										{{tIndex+1}} ) <a href="quotationfilePath/{{AgencyTariffData.agencyTariffId}}/{{filelist.filename}}" download="{{filelist.filename}}" 
											style="color: green">{{filelist.filename}}</a>
										
										<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(AgencyTariffData.fileList,filelist.filename,tIndex)"
											data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
							

								</div>
							</div>
							</div>
							</div> -->	


							<!-- ADDED BY SUNDAR -->
						</div>
						<div class="col-sm-12 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-4 control-label">
									<br> <label> Agents Location / Address <span
										style="color: red;">*</span>
									</label>
								</div>
								<div class="col-md-5">
									<textarea ng-model="AgencyTariffData.agentAddress"
										name="Agent Address" class="custom-scroll width_100" rows="2"
										style="resize: none">
         							</textarea>
								</div>
							</div>
							<!-- 	<div class="form-group">
								<label class="col-md-4 control-label"> Voyage
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity  list="voyageList" property="AgencyTariffData.voyage" id="voyage"></selectivity>
								</div>
								</div> -->
							<div class="form-group">
								<label class="col-md-4 control-label"> Currency <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="currencyList"
										property="AgencyTariffData.currency" id="currency"></selectivity>
								</div>
							</div>
							<div class="form-group" id="fromdate" style="display: none;">
								<label class="col-md-4 control-label"> From Date <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="AgencyTariffData.fromDate" placeholder="dd/mm/yyyy"
											id="fromDate" value="{{AgencyTariffData.fromDate}}" /> <span
											class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group" id="effectivedate" style="display: none;">
								<label class="col-md-4 control-label"> Effective Date <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="AgencyTariffData.effectiveDate"
											placeholder="dd/mm/yyyy" id="effectiveDate"
											value="{{AgencyTariffData.effectiveDate}}" ng-change="effectiveDateChanged()"/> <span
											class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group" id="effectiveTodate">
								<label class="col-md-4 control-label"> Effective To Date
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="AgencyTariffData.effectiveToDate"
											placeholder="dd/mm/yyyy" id="effectiveToDate"
											value="{{AgencyTariffData.effectiveToDate}}" ng-change="effectiveDateChanged()" /> <span
											class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Terms Of Payment
								</label>
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline"
										ng-init="AgencyTariffData.paymentTerms='box'">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.paymentTerms" value="agf"
											name="Lump Sum"
											ng-change="onRadioChange(AgencyTariffData.paymentTerms);">
											<i></i> Lump Sum
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.paymentTerms" value="box"
											name="BoxCo"
											ng-change="onRadioChange(AgencyTariffData.paymentTerms);">
											<i></i> BoxCo
										</label>
									</div>

								</div>
							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12"
						ng-if="AgencyTariffData.paymentTerms=='agf'">
						<div class="form-group">
							<div class="col-sm-6 col-md-6 col-lg-6">
								<label class="col-md-6 control-label"> Amount <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5 p-l-23 p-r-3">
									<input type="text" class="form-control input-sm"
										name="Lump Sum Amount" ng-model="AgencyTariffData.lumpSumAmt"
										validator="required" id="lumpSumAmtTxt"
										ng-blur="onChangeDecimal('lumpSumAmtTxt',AgencyTariffData.lumpSumAmt)"
										valid-method="submit" message-id="lumpSumAmtTxt">
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<label class="col-md-4 control-label p-r-27">Lump Sum </label>
								<div class="col-md-8 line-height-30 p-l-0">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyLumpSum" value="call"
											checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyLumpSum" value="vessel"
											checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyLumpSum" value="month"
											checked="checked"> <i></i> Per Month
										</label>
									</div>
								</div>
							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12"
						ng-if="AgencyTariffData.paymentTerms=='box'">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-6 control-label"> </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<label class="col-md-3 control-label">MARSALINER Vessels</label> <label
									class="col-md-5 control-label">Non-MARSALINER Vessels</label>
							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12"
						ng-if="AgencyTariffData.paymentTerms=='box'">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> Vessel
									Attendance Fees/Husbandry Fees </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Attendance Fees SSF"
										ng-model="AgencyTariffData.attendanceFeesSSF"
										validator="required" id="attendanceFeesSSFTxt"
										ng-blur="onChangeDecimal('attendanceFeesSSFTxt',AgencyTariffData.attendanceFeesSSF)"
										valid-method="submit" message-id="attendanceFeesSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Husbandary Fees Non-SSF"
										ng-model="AgencyTariffData.attendanceFeesNonSSF"
										validator="required" id="attendanceFeesNonSSFTxt"
										valid-method="submit" message-id="attendanceFeesNonSSF"
										ng-blur="onChangeDecimal('attendanceFeesNonSSFTxt',AgencyTariffData.attendanceFeesNonSSF)">
								</div>
							</div>
						</div>
						<!-- NEWLY ADDED BY SUNDAR -->
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> SUPERVISION FEE
								</label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Supervision Fees SSF"
										ng-model="AgencyTariffData.supervisionFeesSSF"
										validator="required" id="supervisionFeesSSFTxt"
										ng-blur="onChangeDecimal('supervisionFeesSSFTxt',AgencyTariffData.supervisionFeesSSF)"
										valid-method="submit" message-id="supervisionFeesSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Supervision Fees Non SSF"
										ng-model="AgencyTariffData.supervisionFeesNonSSF"
										validator="required" id="supervisionFeesNonSSFTxt"
										valid-method="submit" message-id="supervisionFeesNonSSF"
										ng-blur="onChangeDecimal('supervisionFeesNonSSFTxt',AgencyTariffData.supervisionFeesNonSSF)">
								</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> GST </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm" name="GST SSF"
										ng-model="AgencyTariffData.gstSSF" validator="required"
										id="gstSSFTxt"
										ng-blur="onChangeDecimal('gstSSFTxt',AgencyTariffData.gstSSF)"
										valid-method="submit" message-id="gstSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="GST Non SSF" ng-model="AgencyTariffData.gstNonSSF"
										validator="required" id="gstNonSSFTxt" valid-method="submit"
										message-id="gstNonSSF"
										ng-blur="onChangeDecimal('gstNonSSFTxt',AgencyTariffData.gstNonSSF)">
								</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> DARDANELLES IN </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Dardanelles In SSF"
										ng-model="AgencyTariffData.dardanellesInSSF"
										validator="required" id="dardanellesInSSFTxt"
										ng-blur="onChangeDecimal('dardanellesInSSFTxt',AgencyTariffData.dardanellesInSSF)"
										valid-method="submit" message-id="dardanellesInSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Dardanelles In Non SSF"
										ng-model="AgencyTariffData.dardanellesInNonSSF"
										validator="required" id="dardanellesInNonSSFTxt"
										valid-method="submit" message-id="dardanellesInNonSSF"
										ng-blur="onChangeDecimal('dardanellesInNonSSFTxt',AgencyTariffData.dardanellesInNonSSF)">
								</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> DARDANELLES OUT
								</label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Dardanelles Out SSF"
										ng-model="AgencyTariffData.dardanellesOutSSF"
										validator="required" id="dardanellesOutSSFTxt"
										ng-blur="onChangeDecimal('dardanellesOutSSFTxt',AgencyTariffData.dardanellesOutSSF)"
										valid-method="submit" message-id="dardanellesOutSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Dardanelles Out Non SSF"
										ng-model="AgencyTariffData.dardanellesOutNonSSF"
										validator="required" id="dardanellesOutNonSSFTxt"
										valid-method="submit" message-id="dardanellesOutNonSSF"
										ng-blur="onChangeDecimal('dardanellesOutNonSSFTxt',AgencyTariffData.dardanellesOutNonSSF)">
								</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> COMMUNICATIONS
									DARDANELLES IN </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Communications Dardanelles In SSF"
										ng-model="AgencyTariffData.communicationsDardanellesInSSF"
										validator="required" id="communicationsDardanellesInSSFTxt"
										ng-blur="onChangeDecimal('communicationsDardanellesInSSFTxt',AgencyTariffData.communicationsDardanellesInSSF)"
										valid-method="submit"
										message-id="communicationsDardanellesInSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Communications Dardanelles In Non SSF"
										ng-model="AgencyTariffData.communicationsDardanellesInNonSSF"
										validator="required" id="communicationsDardanellesInNonSSFTxt"
										valid-method="submit"
										message-id="communicationsDardanellesInNonSSF"
										ng-blur="onChangeDecimal('communicationsDardanellesInNonSSFTxt',AgencyTariffData.communicationsDardanellesInNonSSF)">
								</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> COMMUNICATIONS
									DARDANELLES OUT </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Communications Dardanelles Out SSF"
										ng-model="AgencyTariffData.communicationsDardanellesOutSSF"
										validator="required" id="communicationsDardanellesOutSSFTxt"
										ng-blur="onChangeDecimal('communicationsDardanellesOutSSFTxt',AgencyTariffData.communicationsDardanellesOutSSF)"
										valid-method="submit"
										message-id="communicationsDardanellesOutSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Communications Dardanelles Out Non SSF"
										ng-model="AgencyTariffData.communicationsDardanellesOutNonSSF"
										validator="required"
										id="communicationsDardanellesOutNonSSFTxt"
										valid-method="submit"
										message-id="communicationsDardanellesOutNonSSF"
										ng-blur="onChangeDecimal('communicationsDardanellesOutNonSSFTxt',AgencyTariffData.communicationsDardanellesOutNonSSF)">
								</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> INFORMATION
									SERVICE FEE </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Information Service Fees SSF"
										ng-model="AgencyTariffData.informationServiceFeesSSF"
										validator="required" id="informationServiceFeesSSFTxt"
										ng-blur="onChangeDecimal('informationServiceFeesSSFTxt',AgencyTariffData.informationServiceFeesSSF)"
										valid-method="submit" message-id="informationServiceFeesSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Information Service Fees Non SSF"
										ng-model="AgencyTariffData.informationServiceFeesNonSSF"
										validator="required" id="informationServiceFeesNonSSFTxt"
										ng-blur="onChangeDecimal('informationServiceFeesNonSSFTxt',AgencyTariffData.informationServiceFeesNonSSF)"
										valid-method="submit"
										message-id="informationServiceFeesNonSSF">
								</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> BERTHING
									FACILITATE FEE </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Berthing Facilitate Fees SSF"
										ng-model="AgencyTariffData.berthingFacilitateFeesSSF"
										validator="required" id="berthingFacilitateFeesSSFTxt"
										ng-blur="onChangeDecimal('berthingFacilitateFeesSSFTxt',AgencyTariffData.berthingFacilitateFeesSSF)"
										valid-method="submit" message-id="berthingFacilitateFeesSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Berthing Facilitate Fees Non SSF"
										ng-model="AgencyTariffData.berthingFacilitateFeesNonSSF"
										validator="required" id="berthingFacilitateFeesNonSSFTxt"
										ng-blur="onChangeDecimal('berthingFacilitateFeesNonSSFTxt',AgencyTariffData.berthingFacilitateFeesNonSSF)"
										valid-method="submit"
										message-id="berthingFacilitateFeesNonSSF">
								</div>
							</div>
						</div>
						
						<!-- NEWLY ADDED BY SUNDAR -->
						
						<!-- ADDED BY JAWAHIR (TT2500041) -->

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> ADMINISTRATIVE </label>
							</div>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Administrative Fee SSF"
										ng-model="AgencyTariffData.administrativeFeeSSF"
										validator="required" id="administrativeFeeSSFTxt"
										ng-blur="onChangeDecimal('administrativeFeeSSFTxt',AgencyTariffData.administrativeFeeSSF)"
										valid-method="submit" message-id="administrativeFeeSSF">
								</div>
								<div class="col-md-5 control-label">
									<input type="text" class="form-control input-sm"
										name="Administrative Fee Non SSF"
										ng-model="AgencyTariffData.administrativeFeeNonSSF"
										validator="required" id="administrativeFeeNonSSFTxt"
										ng-blur="onChangeDecimal('administrativeFeeNonSSFTxt',AgencyTariffData.administrativeFeeNonSSF)"
										valid-method="submit"
										message-id="administrativeFeeNonSSF">
								</div>
							</div>
						</div>
						
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12"
						ng-if="AgencyTariffData.paymentTerms=='box'">
						<fieldset class="b-a p-b-5 p-r-0 p-l-0">
							<label class="col-md-2 control-label"> Box
								Commission(BoxCo) </label>
						</fieldset>
					</div>
					<div class="col-sm-8 col-md-6 col-lg-6">
						<div class="form-group">
							<label class="col-md-10 control-label">Regular</label>
						</div>
					</div>

					<div class="col-sm-8 col-md-6 col-lg-6">
						<div class="form-group">
							<label class="col-md-6 control-label">Transhipment</label>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12 p-t-10"
						ng-if="AgencyTariffData.paymentTerms=='box'">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label">Exempted Slot </label>
							</div>
							<div class="form-group p-t-10">
								<label class="col-md-12 control-label">Exempted Customer
								</label>
							</div>

							<!-- NEWLY ADDED BY SUNDAR -->

							<div class="form-group">
								<label class="col-md-12 control-label"> Container Types:
								</label>
							</div>

							<div class="form-group">
								<label class="col-md-12 control-label"> Export Laden
									Types <span style="color: red;">*</span>
								</label>
							</div>

							<div class="form-group">
								<label class="col-md-12 control-label"> Export Empty
									Types <span style="color: red;">*</span>
								</label>
							</div>

							<div class="form-group">
								<label class="col-md-12 control-label"> Import Laden
									Types <span style="color: red;">*</span>
								</label>
							</div>

							<div class="form-group">
								<label class="col-md-12 control-label"> Import Empty
									Types <span style="color: red;">*</span>
								</label>
							</div>

							<!-- NEWLY ADDED BY SUNDAR -->

							<div class="form-group">
								<label class="col-md-12 control-label"> Basics of
									Payments : </label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Export Laden <span
									style="color: red;">*</span>
								</label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"
									style="padding-top: 26px;"> </label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Export Empty <span
									style="color: red;">*</span>
								</label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"
									style="padding-top: 27px;"> </label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Import Laden <span
									style="color: red;">*</span>
								</label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"
									style="padding-top: 27px;"> </label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Import Empty <span
									style="color: red;">*</span>
								</label>
							</div>
							
							<!-- NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION START -->
							
							<div class="form-group">
								<label class="col-md-12 control-label"
									style="padding-top: 27px;"> </label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Import Slot Kill <span
									style="color: red;">*</span>
								</label>
							</div>
							
							<div class="form-group">
								<label class="col-md-12 control-label"
									style="padding-top: 27px;"> </label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Export Slot Kill <span
									style="color: red;">*</span>
								</label>
							</div>
							
							<!-- NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION END -->

							<!-- NEWLY ADDED -->


							<!--  <div class="form-group">
        <label class="col-md-12 control-label"> TB Basics of Payments :
        </label>
       </div>
       <div class="form-group">
        <label class="col-md-12 control-label"> TB Export Laden <span style="color: red;">*</span>
        </label>
       </div>
       <div class="form-group">
        <label class="col-md-12 control-label" style="padding-top: 26px;"> 
        </label>
       </div>
       <div class="form-group">
        <label class="col-md-12 control-label"> TB Export Empty <span style="color: red;">*</span>
        </label>
       </div>
         <div class="form-group">
        <label class="col-md-12 control-label" style="padding-top: 27px;"> 
        </label>
       </div>
       <div class="form-group">
        <label class="col-md-12 control-label"> TB Import Laden <span style="color: red;">*</span>
        </label>
       </div>
         <div class="form-group">
        <label class="col-md-12 control-label" style="padding-top: 27px;"> 
        </label>
       </div>
       <div class="form-group">
        <label class="col-md-12 control-label"> TB Import Empty <span style="color: red;">*</span>
        </label>
       </div>
        -->
							<!-- END  -->

						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<select id="txtSlotAgent" multiple="multiple"
									name="multiselect[]" ng-model="AgencyTariffData.slot"
									ng-options="master.agentCode as master.agentName for master in slotList"
									data-dropdownmultiselect>
									<option data-ng-repeat="master in slotList"
										value="{{getOptionId(master)}}"
										ng-selected="isOptionSelected(master)"
										data-ng-bind-template="{{master.agentName}}"></option>
								</select>
							</div>
							<div class="form-group">
								<select id="txtMloAgent" multiple="multiple" name="txtMloAgent"
									ng-model="AgencyTariffData.customer"
									ng-options="master.agentCode as master.agentName for master in mloList"
									data-dropdownmultiselect>
									<option data-ng-repeat="master in mloList"
										value="{{getOptionId(master)}}"
										ng-selected="isOptionSelected(master)"
										data-ng-bind-template="{{master.agentName}}"></option>
								</select>
							</div>

							<div class="form-group">

								<!-- NEWLY ADDED BY SUNDAR -->

								<div class="col-md-5">
									<label class="col-md-10 control-label">20's</label>
								</div>

								<div class="col-md-5">
									<label class="col-md-10 control-label">40's</label>
								</div>

								<br></br>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Laden Twenty"
										ng-model="AgencyTariffData.exportLadenTwenty"
										validator="numbersonly" id="exportLadenTwentyTxt"
										valid-method="submit" message-id="exportLadenTwenty"
										ng-blur="onChangeDecimal('exportLadenTwentyTxt',AgencyTariffData.exportLadenTwenty)">
								</div>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Laden Fourty"
										ng-model="AgencyTariffData.exportLadenFourty"
										validator="numbersonly" id="exportLadenFourtyTxt"
										valid-method="submit" message-id="exportLadenFourty"
										ng-blur="onChangeDecimal('exportLadenFourtyTxt',AgencyTariffData.exportLadenFourty)">
								</div>

								<br></br>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Empty Twenty"
										ng-model="AgencyTariffData.exportEmptyTwenty"
										validator="numbersonly" id="exportEmptyTwentyTxt"
										valid-method="submit" message-id="exportEmptyTwenty"
										ng-blur="onChangeDecimal('exportEmptyTwentyTxt',AgencyTariffData.exportEmptyTwenty)">
								</div>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Empty Fourty"
										ng-model="AgencyTariffData.exportEmptyFourty"
										validator="numbersonly" id="exportEmptyFourtyTxt"
										valid-method="submit" message-id="exportEmptyFourty"
										ng-blur="onChangeDecimal('exportEmptyFourtyTxt',AgencyTariffData.exportEmptyFourty)">
								</div>

								<br></br>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Laden Twenty"
										ng-model="AgencyTariffData.importLadenTwenty"
										validator="numbersonly" id="importLadenTwentyTxt"
										valid-method="submit" message-id="importLadenTwenty"
										ng-blur="onChangeDecimal('importLadenTwentyTxt',AgencyTariffData.importLadenTwenty)">
								</div>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Laden Fourty"
										ng-model="AgencyTariffData.importLadenFourty"
										validator="numbersonly" id="importLadenFourtyTxt"
										valid-method="submit" message-id="importLadenFourty"
										ng-blur="onChangeDecimal('importLadenFourtyTxt',AgencyTariffData.importLadenFourty)">
								</div>

								<br></br>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Empty Twenty"
										ng-model="AgencyTariffData.importEmptyTwenty"
										validator="numbersonly" id="importEmptyTwentyTxt"
										valid-method="submit" message-id="importEmptyTwenty"
										ng-blur="onChangeDecimal('importEmptyTwentyTxt',AgencyTariffData.importEmptyTwenty)">
								</div>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Empty Fourty"
										ng-model="AgencyTariffData.importEmptyFourty"
										validator="numbersonly" id="importEmptyFourtyTxt"
										valid-method="submit" message-id="importEmptyFourty"
										ng-blur="onChangeDecimal('importEmptyFourtyTxt',AgencyTariffData.importEmptyFourty)">
								</div>

								<br></br>

								<!-- NEWLY ADDED BY SUNDAR -->


								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline ">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.expLadenPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.expLadenPaymentBasics" value="Box">
											<i></i> Per Box
										</label>
									</div>

								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Laden SSF"
										ng-model="AgencyTariffData.exportLadenSSF"
										validator="numbersonly" id="exportLadenSSFTxt"
										valid-method="submit" message-id="exportLadenSSF"
										ng-blur="onChangeDecimal('exportLadenSSFTxt',AgencyTariffData.exportLadenSSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Laden Non-SSF"
										ng-model="AgencyTariffData.exportLadenNonSSF"
										validator="numbersonly" id="exportLadenNonSSFTxt"
										valid-method="submit" message-id="exportLadenNonSSF"
										ng-blur="onChangeDecimal('exportLadenNonSSFTxt',AgencyTariffData.exportLadenNonSSF)">
								</div>


								<div class="col-md-12 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.expEmtyPaymentBasics" value="Term">
											<i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.expEmtyPaymentBasics" value="Box">
											<i></i> Per Box
										</label>
									</div>
								</div>

							</div>
							<div class="form-group">
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Empty SSF"
										ng-model="AgencyTariffData.exportEmptySSF"
										validator="numbersonly" id="exportEmptySSFTxt"
										valid-method="submit" message-id="exportEmptySSF"
										ng-blur="onChangeDecimal('exportEmptySSFTxt',AgencyTariffData.exportEmptySSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Empty Non-SSF"
										ng-model="AgencyTariffData.exportEmptyNonSSF"
										validator="numbersonly" id="exportEmptyNonSSFTxt"
										valid-method="submit" message-id="exportEmptyNonSSF"
										ng-blur="onChangeDecimal('exportEmptyNonSSFTxt',AgencyTariffData.exportEmptyNonSSF)">
								</div>

								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.impLadenPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.impLadenPaymentBasics" value="Box">
											<i></i> Per Box
										</label>
									</div>
								</div>

							</div>
							<div class="form-group">
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Laden SSF"
										ng-model="AgencyTariffData.importLandanSSF"
										validator="numbersonly" id="importLandanSSFTxt"
										valid-method="submit" message-id="importLandanSSF"
										ng-blur="onChangeDecimal('importLandanSSFTxt',AgencyTariffData.importLandanSSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Laden Non-SSF"
										ng-model="AgencyTariffData.importLandanNonSSF"
										validator="numbersonly" id="importLandanNonSSFTxt"
										valid-method="submit" message-id="importLandanNonSSF"
										ng-blur="onChangeDecimal('importLandanNonSSFTxt',AgencyTariffData.importLandanNonSSF)">
								</div>

								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.impEmptyPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.impEmptyPaymentBasics" value="Box">
											<i></i> Per Box
										</label>
									</div>

								</div>
							</div>
							<div class="form-group">
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Empty SSF"
										ng-model="AgencyTariffData.importEmptySSF"
										validator="numbersonly" id="importEmptySSFTxt"
										valid-method="submit" message-id="importEmptySSF"
										ng-blur="onChangeDecimal('importEmptySSFTxt',AgencyTariffData.importEmptySSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Empty Non-SSF"
										ng-model="AgencyTariffData.importEmptyNonSSF"
										validator="numbersonly" id="importEmptyNonSSFTxt"
										valid-method="submit" message-id="importEmptyNonSSF"
										ng-blur="onChangeDecimal('importEmptyNonSSFTxt',AgencyTariffData.importEmptyNonSSF)">
								</div>
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.slotKillImpPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.slotKillImpPaymentBasics" value="Box">
											<i></i> Per Box
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Slot Kill Import SSF"
										ng-model="AgencyTariffData.slotKillImportSSF"
										validator="numbersonly" id="slotKillImportSSFTxt"
										valid-method="submit" message-id="slotKillImportSSF"
										ng-blur="onChangeDecimal('slotKillImportSSFTxt',AgencyTariffData.slotKillImportSSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Slot Kill Import Non-SSF"
										ng-model="AgencyTariffData.slotKillImportNonSSF"
										validator="numbersonly" id="slotKillImportNonSSFTxt"
										valid-method="submit" message-id="slotKillImportNonSSF"
										ng-blur="onChangeDecimal('slotKillImportNonSSFTxt',AgencyTariffData.slotKillImportNonSSF)">
								</div>
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.slotKillExpPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.slotKillExpPaymentBasics" value="Box">
											<i></i> Per Box
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Slot Kill Export SSF"
										ng-model="AgencyTariffData.slotKillExportSSF"
										validator="numbersonly" id="slotKillExportSSFTxt"
										valid-method="submit" message-id="slotKillExportSSF"
										ng-blur="onChangeDecimal('slotKillExportSSFTxt',AgencyTariffData.slotKillExportSSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Slot Kill Export Non-SSF"
										ng-model="AgencyTariffData.slotKillExportNonSSF"
										validator="numbersonly" id="slotKillExportNonSSFTxt"
										valid-method="submit" message-id="slotKillExportNonSSF"
										ng-blur="onChangeDecimal('slotKillExportNonSSFTxt',AgencyTariffData.slotKillExportNonSSF)">
								</div>
							</div>

							<!-- ADDED NEWLY -->

							<!-- <div class="form-group" >
       <div class="col-md-8 line-height-30">
   <div class="radio radio-inline ">
            <label class="i-checks">
              <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.tbExpLadenPaymentBasics" value="Term"> 
              <i></i>
              Per Teu
           </label>
       </div>
    <div class="radio radio-inline">
            <label class="i-checks">
              <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.tbExpLadenPaymentBasics" value="Box" >
              <i></i>
              Per Box
           </label>
    </div>
  
  </div>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Export Laden SSF" ng-model="AgencyTariffData.tbExportLadenSSF" validator="numbersonly" id="tbExportLadenSSFTxt"
          valid-method="submit" message-id="tbExportLadenSSF" ng-blur="onChangeDecimal('tbExportLadenSSFTxt',AgencyTariffData.tbExportLadenSSF)">
        </div>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Export Laden Non-SSF" ng-model="AgencyTariffData.tbExportLadenNonSSF" validator="numbersonly"
          id="tbExportLadenNonSSFTxt" valid-method="submit" message-id="tbExportLadenNonSSF"
          ng-blur="onChangeDecimal('tbExportLadenNonSSFTxt',AgencyTariffData.tbExportLadenNonSSF)">
        </div>
        
       
         <div class="col-md-12 line-height-30">
         <div class="radio radio-inline">
                  <label class="i-checks">
                    <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.tbExpEmtyPaymentBasics" value="Term"> 
                    <i></i>
                    Per Teu
                 </label>
                  </div>
               <div class="radio radio-inline">
                  <label class="i-checks">
                    <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.tbExpEmtyPaymentBasics" value="Box" >
                    <i></i>
                    Per Box
                 </label>
               </div>
        </div>
       
       </div>
       <div class="form-group">
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Export Empty SSF" ng-model="AgencyTariffData.tbExportEmptySSF" validator="numbersonly" id="tbExportEmptySSFTxt"
          valid-method="submit" message-id="tbExportEmptySSF" ng-blur="onChangeDecimal('tbExportEmptySSFTxt',AgencyTariffData.tbExportEmptySSF)">
        </div>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Export Empty Non-SSF" ng-model="AgencyTariffData.tbExportEmptyNonSSF" validator="numbersonly"
          id="tbExportEmptyNonSSFTxt" valid-method="submit" message-id="tbExportEmptyNonSSF"
          ng-blur="onChangeDecimal('tbExportEmptyNonSSFTxt',AgencyTariffData.tbExportEmptyNonSSF)">
        </div>
       
   <div class="col-md-8 line-height-30">
   <div class="radio radio-inline">
            <label class="i-checks">
              <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.tbImpLadenPaymentBasics" value="Term"> 
              <i></i>
              Per Teu
           </label>
       </div>
    <div class="radio radio-inline">
            <label class="i-checks">
              <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.tbImpLadenPaymentBasics" value="Box" >
              <i></i>
              Per Box
           </label>
    </div>
  </div>
 
       </div>
       <div class="form-group">
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Import Laden SSF" ng-model="AgencyTariffData.tbImportLandanSSF" validator="numbersonly"
          id="tbImportLandanSSFTxt" valid-method="submit" message-id="tbImportLandanSSF" ng-blur="onChangeDecimal('tbImportLandanSSFTxt',AgencyTariffData.tbImportLandanSSF)">
        </div>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Import Laden Non-SSF" ng-model="AgencyTariffData.tbImportLandanNonSSF" validator="numbersonly"
          id="tbImportLandanNonSSFTxt" valid-method="submit" message-id="tbImportLandanNonSSF"
          ng-blur="onChangeDecimal('tbImportLandanNonSSFTxt',AgencyTariffData.tbImportLandanNonSSF)">
        </div>
       
   <div class="col-md-8 line-height-30">
   <div class="radio radio-inline">
            <label class="i-checks">
              <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.tbImpEmptyPaymentBasics" value="Term"> 
              <i></i>
              Per Teu
           </label>
       </div>
    <div class="radio radio-inline">
            <label class="i-checks">
              <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.tbImpEmptyPaymentBasics" value="Box" >
              <i></i>
              Per Box
           </label>
    </div>

  </div>
       </div>
       <div class="form-group">
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Import Empty SSF" ng-model="AgencyTariffData.tbImportEmptySSF" validator="numbersonly" id="tbImportEmptySSFTxt"
          valid-method="submit" message-id="tbImportEmptySSF" ng-blur="onChangeDecimal('tbImportEmptySSFTxt',AgencyTariffData.tbImportEmptySSF)">
        </div>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Import Empty Non-SSF" ng-model="AgencyTariffData.tbImportEmptyNonSSF" validator="numbersonly"
          id="tbImportEmptyNonSSFTxt" valid-method="submit" message-id="tbImportEmptyNonSSF"
          ng-blur="onChangeDecimal('tbImportEmptyNonSSFTxt',AgencyTariffData.tbImportEmptyNonSSF)">
        </div>
       </div> -->

							<!-- END -->

						</div>

						<!-- TRANSHIPMENT -->


						<div class="col-sm-10 col-md-4 col-lg-4">

							<div class="col-md-8 line-height-30">
								<div class="radio radio-inline ">
									<label class="i-checks"> </label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> </label>
								</div>

							</div>

							<div class="col-md-8 line-height-30">
								<div class="radio radio-inline ">
									<label class="i-checks"> </label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> </label>
								</div>

							</div>

							<div class="col-md-8 line-height-5">
								<div class="radio radio-inline ">
									<label class="i-checks"> </label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> </label>
								</div>

							</div>

							<div class="form-group">

								<!-- NEWLY ADDED BY SUNDAR -->

								<div class="col-md-5">
									<label class="col-md-10 control-label">20's</label>
								</div>

								<div class="col-md-5">
									<label class="col-md-10 control-label">40's</label>
								</div>

								<br></br>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Trans Export Laden Twenty"
										ng-model="AgencyTariffData.transExportLadenTwenty"
										validator="numbersonly" id="transExportLadenTwentyTxt"
										valid-method="submit" message-id="transExportLadenTwenty"
										ng-blur="onChangeDecimal('transExportLadenTwentyTxt',AgencyTariffData.transExportLadenTwenty)">
								</div>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Trans Export Laden Fourty"
										ng-model="AgencyTariffData.transExportLadenFourty"
										validator="numbersonly" id="transExportLadenFourtyTxt"
										valid-method="submit" message-id="transExportLadenFourty"
										ng-blur="onChangeDecimal('transExportLadenFourtyTxt',AgencyTariffData.transExportLadenFourty)">
								</div>

								<br></br>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Trans Export Empty Twenty"
										ng-model="AgencyTariffData.transExportEmptyTwenty"
										validator="numbersonly" id="transExportEmptyTwentyTxt"
										valid-method="submit" message-id="transExportEmptyTwenty"
										ng-blur="onChangeDecimal('transExportEmptyTwentyTxt',AgencyTariffData.transExportEmptyTwenty)">
								</div>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Trans Export Empty Fourty"
										ng-model="AgencyTariffData.transExportEmptyFourty"
										validator="numbersonly" id="transExportEmptyFourtyTxt"
										valid-method="submit" message-id="transExportEmptyFourty"
										ng-blur="onChangeDecimal('transExportEmptyFourtyTxt',AgencyTariffData.transExportEmptyFourty)">
								</div>

								<br></br>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Trans Import Laden Twenty"
										ng-model="AgencyTariffData.transImportLadenTwenty"
										validator="numbersonly" id="transImportLadenTwentyTxt"
										valid-method="submit" message-id="transImportLadenTwenty"
										ng-blur="onChangeDecimal('transImportLadenTwentyTxt',AgencyTariffData.transImportLadenTwenty)">
								</div>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Trans Import Laden Fourty"
										ng-model="AgencyTariffData.transImportLadenFourty"
										validator="numbersonly" id="transImportLadenFourtyTxt"
										valid-method="submit" message-id="transImportLadenFourty"
										ng-blur="onChangeDecimal('transImportLadenFourtyTxt',AgencyTariffData.transImportLadenFourty)">
								</div>

								<br></br>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Trans Import Empty Twenty"
										ng-model="AgencyTariffData.transImportEmptyTwenty"
										validator="numbersonly" id="transImportEmptyTwentyTxt"
										valid-method="submit" message-id="transImportEmptyTwenty"
										ng-blur="onChangeDecimal('transImportEmptyTwentyTxt',AgencyTariffData.transImportEmptyTwenty)">
								</div>

								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Trans Import Empty Fourty"
										ng-model="AgencyTariffData.transImportEmptyFourty"
										validator="numbersonly" id="transImportEmptyFourtyTxt"
										valid-method="submit" message-id="transImportEmptyFourty"
										ng-blur="onChangeDecimal('transImportEmptyFourtyTxt',AgencyTariffData.transImportEmptyFourty)">
								</div>

								<br></br>

								<!-- NEWLY ADDED BY SUNDAR -->

								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline ">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.tbExpLadenPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.tbExpLadenPaymentBasics"
											value="Box"> <i></i> Per Box
										</label>
									</div>

								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Laden SSF"
										ng-model="AgencyTariffData.tbExportLadenSSF"
										validator="numbersonly" id="tbExportLadenSSFTxt"
										valid-method="submit" message-id="tbExportLadenSSF"
										ng-blur="onChangeDecimal('tbExportLadenSSFTxt',AgencyTariffData.tbExportLadenSSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Laden Non-SSF"
										ng-model="AgencyTariffData.tbExportLadenNonSSF"
										validator="numbersonly" id="tbExportLadenNonSSFTxt"
										valid-method="submit" message-id="tbExportLadenNonSSF"
										ng-blur="onChangeDecimal('tbExportLadenNonSSFTxt',AgencyTariffData.tbExportLadenNonSSF)">
								</div>


								<div class="col-md-12 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.tbExpEmtyPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.tbExpEmtyPaymentBasics"
											value="Box"> <i></i> Per Box
										</label>
									</div>
								</div>

							</div>
							<div class="form-group">
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Empty SSF"
										ng-model="AgencyTariffData.tbExportEmptySSF"
										validator="numbersonly" id="tbExportEmptySSFTxt"
										valid-method="submit" message-id="tbExportEmptySSF"
										ng-blur="onChangeDecimal('tbExportEmptySSFTxt',AgencyTariffData.tbExportEmptySSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Export Empty Non-SSF"
										ng-model="AgencyTariffData.tbExportEmptyNonSSF"
										validator="numbersonly" id="tbExportEmptyNonSSFTxt"
										valid-method="submit" message-id="tbExportEmptyNonSSF"
										ng-blur="onChangeDecimal('tbExportEmptyNonSSFTxt',AgencyTariffData.tbExportEmptyNonSSF)">
								</div>

								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.tbImpLadenPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.tbImpLadenPaymentBasics"
											value="Box"> <i></i> Per Box
										</label>
									</div>
								</div>

							</div>
							<div class="form-group">
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Laden SSF"
										ng-model="AgencyTariffData.tbImportLandanSSF"
										validator="numbersonly" id="tbImportLandanSSFTxt"
										valid-method="submit" message-id="tbImportLandanSSF"
										ng-blur="onChangeDecimal('tbImportLandanSSFTxt',AgencyTariffData.tbImportLandanSSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Laden Non-SSF"
										ng-model="AgencyTariffData.tbImportLandanNonSSF"
										validator="numbersonly" id="tbImportLandanNonSSFTxt"
										valid-method="submit" message-id="tbImportLandanNonSSF"
										ng-blur="onChangeDecimal('tbImportLandanNonSSFTxt',AgencyTariffData.tbImportLandanNonSSF)">
								</div>

								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.tbImpEmptyPaymentBasics"
											value="Term"> <i></i> Per Teu
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.tbImpEmptyPaymentBasics"
											value="Box"> <i></i> Per Box
										</label>
									</div>

								</div>
							</div>
							<div class="form-group">
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Empty SSF"
										ng-model="AgencyTariffData.tbImportEmptySSF"
										validator="numbersonly" id="tbImportEmptySSFTxt"
										valid-method="submit" message-id="tbImportEmptySSF"
										ng-blur="onChangeDecimal('tbImportEmptySSFTxt',AgencyTariffData.tbImportEmptySSF)">
								</div>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="Import Empty Non-SSF"
										ng-model="AgencyTariffData.tbImportEmptyNonSSF"
										validator="numbersonly" id="tbImportEmptyNonSSFTxt"
										valid-method="submit" message-id="tbImportEmptyNonSSF"
										ng-blur="onChangeDecimal('tbImportEmptyNonSSFTxt',AgencyTariffData.tbImportEmptyNonSSF)">
								</div>
							</div>
						</div>

						<!-- END -->

					</div>
					<div class="col-sm-12 col-md-12 col-lg-12"
						ng-if="AgencyTariffData.paymentTerms=='box'">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-12 control-label"> Basis Of Payment
								</label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Agency
									Conveyance </label>
							</div>
							<div class="form-group p-t-8">
								<label class="col-md-12 control-label"> Basis Of Payment
								</label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Agency
									Communication </label>
							</div>
							<!-- NEWLY ADDED BY SUNDAR -->
							<div class="form-group p-t-8">
								<label class="col-md-12 control-label"> Basis Of Payment
								</label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Transportation &
									Sundries </label>
							</div>
							<!-- NEWLY ADDED BY SUNDAR -->
							
							<!-- NEWLY ADDED BY JAWAHIR -->
							<div class="form-group p-t-8">
								<label class="col-md-12 control-label"> Basis Of Payment
								</label>
							</div>
							<div class="form-group">
								 <label class="col-md-12 control-label"> Stamp Duty and Post Stamps 
								 </label>
							</div>

							 <!-- ADDED BY JAWAHIR FOR LIBYA PORT (TT2500108) -->
							 <div class="form-group p-t-8">
							 	<label class="col-md-12 control-label"> Basis Of Payment
							 	</label>
							 </div>
							 <div class="form-group">
							 	 <label class="col-md-12 control-label"> Correspondence
							 	 </label>
							 </div>

							 <!-- ADDED BY JAWAHIR FOR LIBYA PORT (TT2500108) -->
							 <div class="form-group p-t-8">
							 	<label class="col-md-12 control-label"> Basis Of Payment
							 	</label>
							 </div>
							 <div class="form-group">
							 	 <label class="col-md-12 control-label"> Customs Clearance 
							 	 </label>
							 </div>

							 <!-- ADDED BY JAWAHIR FOR LIBYA PORT (TT2500108) -->
							 <div class="form-group p-t-8">
							 	<label class="col-md-12 control-label"> Basis Of Payment
							 	</label>
							 </div>
							 <div class="form-group">
							 	 <label class="col-md-12 control-label"> Car Hire
							 	 </label>
							 </div>
							 
							<div class="form-group p-t-8">
								 <label class="col-md-12 control-label"> Basis Of Payment
								 </label>
							</div>
							<!-- <div class="form-group">
									<label class="col-md-12 control-label"> Others
									</label>
								</div> -->
							<!-- <div class="form-group">
								<label class="col-md-12 control-label"> Basics Of Payment
									<span style="color: red;">*</span>
								</label>
							</div>
							<div class="form-group">
								<label class="col-md-12 control-label"> Agency Fees
									<span style="color: red;">*</span>
								</label>
							</div> -->
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyConveyancePaymentBasis"
											value="call" checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyConveyancePaymentBasis"
											value="vessel" checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyConveyancePaymentBasis"
											value="month" checked="checked"> <i></i> Per Month
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyConveyancePaymentBasis"
											value="day" checked="checked"> <i></i> Per Day
										</label>
									</div>
								</div>
							</div>




							<div class="form-group">
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Agency Conveyance SSF"
										ng-model="AgencyTariffData.agencyConveyanceSSF"
										validator="numbersonly" id="agencyConveyanceSSFTxt"
										valid-method="submit" message-id="agencyConveyanceSSF"
										ng-blur="onChangeDecimal('agencyConveyanceSSFTxt',AgencyTariffData.agencyConveyanceSSF)">
								</div>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Agency Conveyance Non-SSF"
										ng-model="AgencyTariffData.agencyConveyanceNonSSF"
										validator="numbersonly" id="agencyConveyanceNonSSFTxt"
										valid-method="submit" message-id="agencyConveyanceNonSSF"
										ng-blur="onChangeDecimal('agencyConveyanceNonSSFTxt',AgencyTariffData.agencyConveyanceNonSSF)">
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyCommunicationBasis"
											value="call" checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyCommunicationBasis"
											value="vessel" checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyCommunicationBasis"
											value="month" checked="checked"> <i></i> Per Month
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.agencyCommunicationBasis"
											value="day" checked="checked"> <i></i> Per Day
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Agency Communication SSF"
										ng-model="AgencyTariffData.agencyCommunicationSSF"
										validator="numbersonly" id="agencyCommunicationSSFTxt"
										valid-method="submit" message-id="agencyCommunicationSSF"
										ng-blur="onChangeDecimal('agencyCommunicationSSFTxt',AgencyTariffData.agencyCommunicationSSF)">
								</div>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Agency Communication Non-SSF"
										ng-model="AgencyTariffData.agencyCommunicationNonSSF"
										validator="numbersonly" id="agencyCommunicationNonSSFTxt"
										valid-method="submit" message-id="agencyCommunicationNonSSF"
										ng-blur="onChangeDecimal('agencyCommunicationNonSSFTxt',AgencyTariffData.agencyCommunicationNonSSF)">
								</div>
							</div>
							<!-- NEWLY ADDED BY SUNDAR -->
							<div class="form-group">
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.transportationSundriesBasis"
											value="call" checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.transportationSundriesBasis"
											value="vessel" checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.transportationSundriesBasis"
											value="month" checked="checked"> <i></i> Per Month
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.transportationSundriesBasis"
											value="day" checked="checked"> <i></i> Per Day
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Transportation Sundries SSF"
										ng-model="AgencyTariffData.transportationSundriesSSF"
										validator="numbersonly" id="transportationSundriesSSFTxt"
										valid-method="submit" message-id="transportationSundriesSSF"
										ng-blur="onChangeDecimal('transportationSundriesSSFTxt',AgencyTariffData.transportationSundriesSSF)">
								</div>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Transportation Sundries Non SSF"
										ng-model="AgencyTariffData.transportationSundriesNonSSF"
										validator="numbersonly" id="transportationSundriesNonSSFTxt"
										valid-method="submit"
										message-id="transportationSundriesNonSSF"
										ng-blur="onChangeDecimal('transportationSundriesNonSSFTxt',AgencyTariffData.transportationSundriesNonSSF)">
								</div>
							</div>
							<!-- NEWLY ADDED BY SUNDAR -->
							<!-- NEWLY ADDED BY JAWAHIR (TT2500041)-->
							<div class="form-group">
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.stampDutyPostStampsBasis"
											value="call" checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.stampDutyPostStampsBasis"
											value="vessel" checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.stampDutyPostStampsBasis"
											value="month" checked="checked"> <i></i> Per Month
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.stampDutyPostStampsBasis"
											value="day" checked="checked"> <i></i> Per Day
										</label>
									</div>
								</div>
							</div>
							<!-- ADDED BY JAWAHIR (TT2500041) -->
							<div class="form-group">
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Transportation Sundries SSF"
										ng-model="AgencyTariffData.stampDutyPostStampsSSF"
										validator="numbersonly" id="stampDutyPostStampsSSFTxt"
										valid-method="submit" message-id="stampDutyPostStampsSSF"
										ng-blur="onChangeDecimal('stampDutyPostStampsSSFTxt',AgencyTariffData.stampDutyPostStampsSSF)">
								</div>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Transportation Sundries Non SSF"
										ng-model="AgencyTariffData.stampDutyPostStampsNonSSF"
										validator="numbersonly" id="stampDutyPostStampsNonSSFTxt"
										valid-method="submit"
										message-id="stampDutyPostStampNonsSSF"
										ng-blur="onChangeDecimal('stampDutyPostStampsNonSSFTxt',AgencyTariffData.stampDutyPostStampsNonSSF)">
								</div>
							</div>
							

							<!-- NEWLY ADDED BY JAWAHIR FOR LIBYA PORT (TT2500108)-->
							<div class="form-group">
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.correspondenceBasis"
											value="call" checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.correspondenceBasis"
											value="vessel" checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.correspondenceBasis"
											value="month" checked="checked"> <i></i> Per Month
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.correspondenceBasis"
											value="day" checked="checked"> <i></i> Per Day
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Correspondence SSF"
										ng-model="AgencyTariffData.correspondenceSSF"
										validator="numbersonly" id="correspondenceSSFTxt"
										valid-method="submit" message-id="correspondenceSSF"
										ng-blur="onChangeDecimal('correspondenceSSFTxt',AgencyTariffData.correspondenceSSF)">
								</div>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Correspondence Non SSF"
										ng-model="AgencyTariffData.correspondenceNonSSF"
										validator="numbersonly" id="correspondenceNonSSFTxt"
										valid-method="submit"
										message-id="correspondenceNonsSSF"
										ng-blur="onChangeDecimal('correspondenceNonSSFTxt',AgencyTariffData.correspondenceNonSSF)">
								</div>
							</div>

							<!-- NEWLY ADDED BY JAWAHIR FOR LIBYA PORT (TT2500108)-->
							<div class="form-group">
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.customsClearanceBasis"
											value="call" checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.customsClearanceBasis"
											value="vessel" checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.customsClearanceBasis"
											value="month" checked="checked"> <i></i> Per Month
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.customsClearanceBasis"
											value="day" checked="checked"> <i></i> Per Day
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Customs Clearance SSF"
										ng-model="AgencyTariffData.customsClearanceSSF"
										validator="numbersonly" id="customsClearanceSSFTxt"
										valid-method="submit" message-id="customsClearanceSSF"
										ng-blur="onChangeDecimal('customsClearanceSSFTxt',AgencyTariffData.customsClearanceSSF)">
								</div>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Customs Clearance Non SSF"
										ng-model="AgencyTariffData.customsClearanceNonSSF"
										validator="numbersonly" id="customsClearanceNonSSFTxt"
										valid-method="submit"
										message-id="customsClearanceNonsSSF"
										ng-blur="onChangeDecimal('customsClearanceNonSSFTxt',AgencyTariffData.customsClearanceNonSSF)">
								</div>
							</div>

							<!-- NEWLY ADDED BY JAWAHIR FOR LIBYA PORT (TT2500108)-->
							<div class="form-group">
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.carHireBasis"
											value="call" checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.carHireBasis"
											value="vessel" checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.carHireBasis"
											value="month" checked="checked"> <i></i> Per Month
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.carHireBasis"
											value="day" checked="checked"> <i></i> Per Day
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Car Hire"
										ng-model="AgencyTariffData.carHireSSF"
										validator="numbersonly" id="carHireSSFTxt"
										valid-method="submit" message-id="carHireSSF"
										ng-blur="onChangeDecimal('carHireSSFTxt',AgencyTariffData.carHireSSF)">
								</div>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="Car Hire"
										ng-model="AgencyTariffData.carHireNonSSF"
										validator="numbersonly" id="carHireNonSSFTxt"
										valid-method="submit"
										message-id="carHireNonsSSF"
										ng-blur="onChangeDecimal('carHireNonSSFTxt',AgencyTariffData.carHireNonSSF)">
								</div>
							</div>

							<div class="form-group">
								<div class="col-md-8 line-height-30">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.othersPaymentBasis" value="call"
											checked="checked"> <i></i> Per Call
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.othersPaymentBasis" value="vessel"
											checked="checked"> <i></i> Per Vessel
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.othersPaymentBasis" value="month"
											checked="checked"> <i></i> Per Month
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="AgencyTariffData.othersPaymentBasis" value="day"
											checked="checked"> <i></i> Per Day
										</label>
									</div>
								</div>
							</div>
							<!-- <div class="form-group">
								<div class="col-md-5">
       									<input type="text" class="form-control input-sm" name="Others SSF"  ng-model="AgencyTariffData.othersSSF" validator="numbersonly" id="othersSSFTxt"
          									valid-method="submit" message-id="othersSSF" ng-blur="onChangeDecimal('othersSSFTxt',AgencyTariffData.othersSSF)">
      								</div>
      								<div class="col-md-5">
       									<input type="text" class="form-control input-sm" name="Others Non-SSF"  ng-model="AgencyTariffData.othersNonSSF" validator="numbersonly" id="othersNonSSFTxt"
          									valid-method="submit" message-id="othersNonSSF" ng-blur="onChangeDecimal('othersNonSSFTxt',AgencyTariffData.othersNonSSF)">
      								</div>
							</div> -->
							<!-- <div class="form-group">
									<div class="radio radio-inline">
							         	 <label class="i-checks">
							           	 <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.agencyFeePaymentBasis" value="call"  checked="checked">
							             <i></i>
							             Per Call
							          </label>
        									</div>
        									<div class="radio radio-inline">
							         	 <label class="i-checks">
							           	 <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.agencyFeePaymentBasis" value="vessel" checked="checked">
							             <i></i>
							             	Per Vessel
							          </label>
        									</div>
        									<div class="radio radio-inline">
							         	 <label class="i-checks">
							           	 <input type="radio" class="radiobox style-0" ng_model="AgencyTariffData.agencyFeePaymentBasis" value="month"  checked="checked"> 
							            
							             <i></i>
							             	Per Month
							          </label>
        									</div>
								</div> -->
							<!--  <div class="form-group">
							   <div class="col-md-5">
       									<input type="text" class="form-control input-sm" name="Agency Fees SSF"  ng-model="AgencyTariffData.agencyFeesSSF" validator="required"
          									valid-method="submit" message-id="agencyFeesSSF">
      							   </div>
      							   <div class="col-md-5">
       									<input type="text" class="form-control input-sm" name="Agency Fees Non-SSF"  ng-model="AgencyTariffData.agencyFeesNonSSF" validator="required"
          									valid-method="submit" message-id="agencyFeesNonSSF">
      							   </div>
							</div> -->
						</div>
					</div>

					<fieldset class="b-a p-b-5 p-r-0 p-l-0" style="color: red;">

						<div class="col-sm-12 col-md-12 col-lg-12 p-t-10"
							ng-if="AgencyTariffData.paymentTerms=='box'">

							<div class="col-sm-4 col-md-4 col-lg-4">


								<div class="form-group  p-t-10">
									<label class="col-md-12 control-label">Special Tariff
										Customer</label>
								</div>

								<div class="form-group">
									<label class="col-md-12 control-label"> Basics of
										Payments : </label>
								</div>
								<div class="form-group">
									<label class="col-md-12 control-label"> Export Laden (
										Special ) <span style="color: red;">*</span>
									</label>
								</div>
								<div class="form-group">
									<label class="col-md-12 control-label"
										style="padding-top: 26px;"> </label>
								</div>
								<div class="form-group">
									<label class="col-md-12 control-label"> Export Empty (
										Special ) <span style="color: red;">*</span>
									</label>
								</div>
								<div class="form-group">
									<label class="col-md-12 control-label"
										style="padding-top: 27px;"> </label>
								</div>
								<div class="form-group">
									<label class="col-md-12 control-label"> Import Laden (
										Special ) <span style="color: red;">*</span>
									</label>
								</div>
								<div class="form-group">
									<label class="col-md-12 control-label"
										style="padding-top: 27px;"> </label>
								</div>
								<div class="form-group">
									<label class="col-md-12 control-label"> Import Empty (
										Special ) <span style="color: red;">*</span>
									</label>
								</div>
							</div>
							<div class="col-sm-4 col-md-4 col-lg-4">

								<div class="form-group">
									<select id="txtMloAgent1" multiple="multiple"
										name="txtMloAgent11" ng-model="AgencyTariffData.spclcustomer"
										ng-options="master.agentCode as master.agentName for master in mloList"
										data-dropdownmultiselect>
										<option data-ng-repeat="master in mloList"
											value="{{getOptionId(master)}}"
											ng-selected="isOptionSelected(master)"
											data-ng-bind-template="{{master.agentName}}"></option>
									</select>
								</div>


								<div class="form-group">
									<div class="col-md-8 line-height-30">
										<div class="radio radio-inline ">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="AgencyTariffData.spclexpLadenPaymentBasics"
												value="Term"> <i></i> Per Teu
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="AgencyTariffData.spclexpLadenPaymentBasics"
												value="Box"> <i></i> Per Box
											</label>
										</div>

									</div>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="spcl Export Laden SSF"
											ng-model="AgencyTariffData.spclexportLadenSSF"
											validator="numbersonly" id="spclexportLadenSSFTxt"
											valid-method="submit" message-id="spclexportLadenSSF"
											ng-blur="onChangeDecimal('spclexportLadenSSFTxt',AgencyTariffData.spclexportLadenSSF)">
									</div>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="spcl Export Laden Non-SSF"
											ng-model="AgencyTariffData.spclexportLadenNonSSF"
											validator="numbersonly" id="spclexportLadenNonSSFTxt"
											valid-method="submit" message-id="spclexportLadenNonSSF"
											ng-blur="onChangeDecimal('spclexportLadenNonSSFTxt',AgencyTariffData.spclexportLadenNonSSF)">
									</div>


									<div class="col-md-12 line-height-30">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="AgencyTariffData.spclexpEmtyPaymentBasics"
												value="Term"> <i></i> Per Teu
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="AgencyTariffData.spclexpEmtyPaymentBasics"
												value="Box"> <i></i> Per Box
											</label>
										</div>
									</div>

								</div>
								<div class="form-group">
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="spcl Export Empty SSF"
											ng-model="AgencyTariffData.spclexportEmptySSF"
											validator="numbersonly" id="spclexportEmptySSFTxt"
											valid-method="submit" message-id="spclexportEmptySSF"
											ng-blur="onChangeDecimal('spclexportEmptySSFTxt',AgencyTariffData.spclexportEmptySSF)">
									</div>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="Export Empty Non-SSF"
											ng-model="AgencyTariffData.spclexportEmptyNonSSF"
											validator="numbersonly" id="spclexportEmptyNonSSFTxt"
											valid-method="submit" message-id="spclexportEmptyNonSSF"
											ng-blur="onChangeDecimal('spclexportEmptyNonSSFTxt',AgencyTariffData.spclexportEmptyNonSSF)">
									</div>

									<div class="col-md-8 line-height-30">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="AgencyTariffData.spclimpLadenPaymentBasics"
												value="Term"> <i></i> Per Teu
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="AgencyTariffData.spclimpLadenPaymentBasics"
												value="Box"> <i></i> Per Box
											</label>
										</div>
									</div>

								</div>
								<div class="form-group">
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="spcl Import Laden SSF"
											ng-model="AgencyTariffData.spclimportLandanSSF"
											validator="numbersonly" id="spclimportLandanSSFTxt"
											valid-method="submit" message-id="spclimportLandanSSF"
											ng-blur="onChangeDecimal('spclimportLandanSSFTxt',AgencyTariffData.spclimportLandanSSF)">
									</div>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="spcl Import Laden Non-SSF"
											ng-model="AgencyTariffData.spclimportLandanNonSSF"
											validator="numbersonly" id="spclimportLandanNonSSFTxt"
											valid-method="submit" message-id="spclimportLandanNonSSF"
											ng-blur="onChangeDecimal('spclimportLandanNonSSFTxt',AgencyTariffData.spclimportLandanNonSSF)">
									</div>

									<div class="col-md-8 line-height-30">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="AgencyTariffData.spclimpEmptyPaymentBasics"
												value="Term"> <i></i> Per Teu
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="AgencyTariffData.spclimpEmptyPaymentBasics"
												value="Box"> <i></i> Per Box
											</label>
										</div>

									</div>
								</div>
								<div class="form-group">
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="Import Empty SSF"
											ng-model="AgencyTariffData.spclimportEmptySSF"
											validator="numbersonly" id="spclimportEmptySSFTxt"
											valid-method="submit" message-id="spclimportEmptySSF"
											ng-blur="onChangeDecimal('spclimportEmptySSFTxt',AgencyTariffData.spclimportEmptySSF)">
									</div>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="spcl Import Empty Non-SSF"
											ng-model="AgencyTariffData.spclimportEmptyNonSSF"
											validator="numbersonly" id="spclimportEmptyNonSSFTxt"
											valid-method="submit" message-id="spclimportEmptyNonSSF"
											ng-blur="onChangeDecimal('spclimportEmptyNonSSFTxt',AgencyTariffData.spclimportEmptyNonSSF)">
									</div>
								</div>
							</div>

						</div>
					</fieldset>
					<div class="col-md-12" ng-if="AgencyTariffData.paymentTerms=='box'">
						<div class="col-md-2"></div>
						<div class="col-md-8">
							<div
								class="table table-striped table-bordered table-hover dataTable  b-t b-light b-a">
								<table
									class="table table-striped table-bordered table-hover dataTable  b-t b-light">
									<thead class="dataTables-Main-Head">
										<tr>
											<th colspan=1 class="sorting width_1"></th>
											<th colspan=1 class="sorting width_5 text-center">Charge
												Name</th>
											<th colspan=1 class="sorting width_5 text-center">Amount</th>
										</tr>
										<tr>
									</thead>
									<tbody
										ng-repeat="(trIndex, row) in AgencyTariffData.extraCharges">
										<tr>
											<td><label class="i-checks m-b-none"> <input
													type="checkbox" ng-model="row.select"
													id="section{{trIndex}}"><i></i></label></td>
											<td class="width_5">
												<div class="row">
													<div class="col-xs-8">
														<input type="text" class="form-control input-sm"
															name="Charge Name" data-ng-model="row.extraChargeName"
															required />
													</div>
												</div>
											</td>
											<td class="width_5">
												<div class="row">
													<div class="col-xs-8">
														<input type="text"
															class="form-control input-sm text-right"
															id="extraAmt{{trIndex}}" name="Extra Amount"
															data-ng-model="row.extraAmount"
															ng-blur="onChangeDecimal('extraAmt'+trIndex,row.extraAmount)"
															validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Amount Should be 2 digit"
															step="0.01" />
													</div>
												</div>
											</td>
										</tr>
									</tbody>
								</table>
								<div class="padding-right-5" id="AddOrRmvebtn">
									<button
										ng-click="addOtherFeesRow(AgencyTariffData.extraCharges)"
										class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
										type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button
										ng-click="removeOtherFeesRow(AgencyTariffData.extraCharges)"
										class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										<i class="fa  fa-trash-o"></i>
									</button>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
			<div class="form-actions">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<button class="btn btn-success" type="submit"
							ng-click="submit(agencyTariffAddForm)">
							<i class="fa fa-save"></i> Save
						</button>
						<button class="btn btn-danger" ng-click="cancelView();">
							<i class="fa fa-close"></i> Cancel
						</button>
						<button class="btn btn-info" ng-if="AgencyTariffData.editFix"
							ng-click="resetAgencyTariffEdit()">
							<i class="fa fa-undo"></i> Reset
						</button>
						<button class="btn btn-info" ng-if="!AgencyTariffData.editFix"
							ng-click="resetAgencyTariff()">
							<i class="fa fa-undo"></i> Reset
						</button>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>