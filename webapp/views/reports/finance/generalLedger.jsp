<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  				<%@include file="/views/layout/panel-header-form.jsp"%>
  					<input type="hidden" value="${form_code}" id="form_code_id">
  				<div class="panel-body">
    			<form name="trialBalanceForm" class="form-horizontal" >
    			<div class="row">
					     	<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
									<input type="hidden" id="companyCode" value="${user.companyCode}">
										<label class="col-md-5 control-label"> Company
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<!--  <selectivity list="companyList" property="generalLedger.companyCode" id="companyCode" object="companyCode"></selectivity> -->
											
											 <!-- <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="generalLedger.objCompanyCodes"
											 ng-options="option.text for option in companyList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> -->
											
											<select id="txtCompanyCode" multiple="multiple"
												name="multiselect[]"
												ng-model="generalLedger.objCompanyCodes"
												ng-options="option.id as option.text for option in companyList"
												data-dropdownmultiselect>
												</select>
										</div>
									</div>
								</fieldset>
							</div>
					     	
					
					     	<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">From Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="gl_fromDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="generalLedger.fromDate" name="fromDate" id="fromDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">To Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="gl_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="generalLedger.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
           					</fieldset>
						</div>
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Group Code
										</label>
										<div class="col-md-7">
											<select id="txtGroupCode" multiple="multiple" name="multiselect[]" ng-model="generalLedger.objGroupCodes"
											 ng-options="option.text for option in groupHeadList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
						</div>
						
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Sub group 
										</label>
										<div class="col-md-7">
											<selectivity list="subGroupList" property="generalLedger.subGroupCode" id="subGroupCode" object="subGroupCode"></selectivity>
										</div>
									</div>
								</fieldset>
						</div>
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Main Account
										</label>
										<div class="col-md-7">
											<selectivity list="accountHeadList" property="generalLedger.mainAccountCode" id="accountHeadCode" object="accountHeadCode"></selectivity>
										</div>
									</div>
								</fieldset>
						</div>
						
						 <div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Sub Account
										</label>
										<div class="col-md-7">
											<selectivity list="subAccountCodeList" property="generalLedger.subAccountCode" id="subAccountCode" object="subAccountCode"></selectivity>
										</div>
									</div>
								</fieldset>
						</div> 
						
						<!-- <div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Activity type
										</label>
										<div class="col-md-7">
											<selectivity list="activitytypelist" property="generalLedger.activityCode" id="activityCode" object="activityCode"></selectivity>
										</div>
									</div>
								</fieldset>
						</div>  -->
						
						
														 <div class="col-sm-12 col-md-4 col-lg-4">
								
								
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">Selection Based
											On</label>
										<div class="col-md-7">
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="generalLedger.type"
													value="VSL" name="intercompgroup"> <i></i> Vessel
												</label>
											</div>
											<div class="radio  radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="generalLedger.type"
													value="SER" name="intercompgroup"> <i></i> Service
												</label>
											</div>
											<div class="radio  radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="generalLedger.type"
													value="VOY" name="intercompgroup"> <i></i> Voyage
												</label>
											</div>
										</div>
									</div>
 								</fieldset> 
 								</div>
 								<div class="col-sm-12 col-md-4 col-lg-4">
 								
 								<fieldset> 
									<div class="form-group" ng-if="generalLedger.type === 'VSL'&&generalLedger.activityCode==''">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-7">
											<selectivity list="vesselList"
												property="generalLedger.vesselCode" id="vesselCode"></selectivity>
												
												
										</div>
									</div>
									<div class="form-group" ng-if="generalLedger.type === 'VSL'&&generalLedger.activityCode!=''">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-7">
											<selectivity list="vesselactivityList"
												property="generalLedger.vesselCode" id="vesselCode"></selectivity>
												
												
										</div>
									</div>
									<div class="form-group" ng-if="generalLedger.type === 'SER'&&generalLedger.activityCode==''">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-7">
											<selectivity list="serviceList"
												property="generalLedger.sectorCode" id="sectorCode"></selectivity>
										</div>
									</div>
									
									<div class="form-group" ng-if="generalLedger.type === 'SER'&&generalLedger.activityCode!=''">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-7">
											<selectivity list="serviceactivityList"
												property="generalLedger.sectorCode" id="sectorCode"></selectivity>
										</div>
									</div>
									<div class="form-group" ng-if="generalLedger.type === 'VOY'&&generalLedger.activityCode==''">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-7">
											<selectivity list=voyageList property="generalLedger.voyageCode"
												id="voyageCode"></selectivity>
										</div>
									</div>
									
									<div class="form-group" ng-if="generalLedger.type === 'VOY'&&generalLedger.activityCode!=''">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-7">
											<selectivity list=voyageactivityList property="generalLedger.voyageCode"
												id="voyageCode"></selectivity>
										</div>
									</div>
									
									
									
									
								</fieldset>
								</div>
						
						
						 <div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Currency Type
										</label>
										<div class="col-md-7">
											<selectivity list="currencyTypeList" property="generalLedger.currencyType" id="currencyType" object="currencyType"></selectivity>
										</div>
									</div>
								</fieldset>
						</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
								<div class="form-group">
									<div class="col-md-3"></div>
									<div class="col-md-1">
										<div class="checkbox">
											<label class="i-checks"> <input type="checkbox"
												id="isActive" class="checkbox style-0" name="Active"
												ng-model="isRelatedParty" /> <i></i>
											</label>
										</div>
									</div>
									<label class="col-md-4 control-label"> Related Party </label>
									
								</div>
								</fieldset>
						</div>
					
				</div>
				<!-- 		<a id="GLExport" stype="display:none"
						href="filePath/filename"
						download="GeneralLedger.xlsx"></a> -->
						<!-- <a id="GLExport" style="display: none"
								ng-href={{filePath}} download={{fileName}}></a> -->

						<a id="GLExport" style="display: none"
							ng-href="{{ 'filePath/' + exportedFileName }}"
							download="{{ exportedFileName }}"> </a> 
						
						<a id="GLExport1"
							stype="display:none"
							ng-href="{{ 'filePath/' + exportedFileName }}"
							download="{{ exportedFileName }}">
						</a> 
						
						<a id="GLExport2"
							stype="display:none" 
							ng-href="{{ 'filePath/' + exportedFileName }}"
							download="{{ exportedFileName }}"></a>
							
						<a id="GLExport3"
							stype="display:none" 
							ng-href="{{ 'filePath/' + exportedFileName }}"
							download="{{ exportedFileName }}"></a>
							
						<!-- Form Action -->
						<div class="form-actions">
					         <div class="row">
						          <div class="col-md-12 ">
						          		 <security:authorize access="hasRole('${form_code}_${view}')">
           							<button class="btn btn-success" ng-click="viewGeneralLedgerReport()" ng-disabled="generalLedger.glcheck">
            								<i class="fa fa-search"></i>View Report
           							</button>
           							</security:authorize>
           							
           							
           							 <security:authorize access="hasRole('${form_code}_${view}')">
           							<button class="btn btn-success" ng-click="viewGeneralLedgerReportNew()" ng-disabled="generalLedger.glcheckCuuBased">
            								<i class="fa fa-search"></i>View Report (Currency Based)
           							</button>
           							</security:authorize>
           							
           							 <security:authorize access="hasRole('${form_code}_${export}')">
										

										<button class="btn btn-primary" ng-click="exportGeneralLedgerExcelOP()" ng-disabled="generalLedger.glexcheck">
            								<i class="fa fa-search"></i>Export Excel
           							</button>
           							</security:authorize>  
           							                
                                	<security:authorize access="hasRole('${form_code}_${export}')">
                                    <button class="btn btn-primary" ng-click="exportGeneralLedgerExcel()" ng-disabled="generalLedger.glexacheck">
                                      <i class="fa fa-search"></i>Export Excel By Account Head
                                    </button>
                                    </security:authorize> 
                                    
                                     <security:authorize access="hasRole('${form_code}_${export}')">
                                    <button class="btn btn-primary" ng-click="exportGeneralLedgerExcelCurrBasedOp()" ng-disabled="generalLedger.glexopcheckCurrBased">
                                      <i class="fa fa-search"></i>Export Excel (Currency Based)
                                    </button>
                                    </security:authorize> 
                                    
                                    <security:authorize access="hasRole('${form_code}_${export}')">
                                    <button class="btn btn-primary" ng-click="exportGeneralLedgerExcelCurrBased()" ng-disabled="generalLedger.glexldcheckCurrBased">
                                      <i class="fa fa-search"></i>Export Excel By Account Head(Currency Based)
                                    </button>
                                    </security:authorize> 
                                    
                                   <%--  <security:authorize access="hasRole('${form_code}_${export}')">
                                    <button class="btn btn-primary" ng-click="exportTransactionLevelExcel()" ng-disabled="generalLedger.glexopcheck">
                                      <i class="fa fa-search"></i>Export with Op Balance
                                    </button>
                                    </security:authorize> 
                                    
                                    <security:authorize access="hasRole('${form_code}_${export}')">
                                    <button class="btn btn-primary" ng-click="generateLedgerSeqExcel()" ng-disabled="generalLedger.glexldcheck">
                                      <i class="fa fa-search"></i>Export Excel By Ledger Seq No
                                    </button>
                                    </security:authorize>  --%>
                                    
                                    <a id="GLSeqExport" stype="display:none"
						href="filePath/GLSequenceBasedReport.xlsx"
						download="GLSequenceBasedReport.xlsx"></a>
                              
                              
                             <!--     	<button class="btn btn-success" class="btn btn-success" ng-click="printLedger()">
						            Print
						           </button> -->
						           
						           				           
						           
    <button class="btn btn-info" type="reset" class="btn btn-success" ng-click="formreset()">
						            <i class="fa fa-undo"></i>Reset
						           </button>
						           
						          </div>
        						 </div>
       					</div>
         				<br>
         				<div class="row">
         					<div class="col-xs-12">
         				 		<div id="jqgrid">
									<table id="generalLedgerGrid"></table>
									<div id="generalLedgerPage"></div>
								</div>
							</div>
         				</div>	
					     	

					</form>
				</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>