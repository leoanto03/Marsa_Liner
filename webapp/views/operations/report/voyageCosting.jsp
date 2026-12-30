<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a>Reports</a></li>
				<li><a x-ui-sref="app.operation.report">Voyage Cost</a></li>

			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="voyageCostingForm" role="form"
				ng-submit="exportData(voyageCostingForm,voyageCosting)" novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-3 control-label ">VESSEL</label>
								<div class="col-md-5">
									<selectivity list="vesselList"
										property="voyageCosting.vesselId" id="vesselId"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VESSEL')"
											style="margin-top: -30px; margin-left: 180px;">
											<i class="fa fa-times"></i>
										</button>
									</span>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-0 control-label ">VOYAGE</label>
								<div class="col-md-5">
									<selectivity list="voyageList"
										property="voyageCosting.voyageNo" id="voyageNo"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VOYAGE')"
											style="margin-top: -30px; margin-left: 181px;">
											<i class="fa fa-times"></i>
										</button>
									</span>
								</div>
							</div>

						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button id="exportXl" type="button" ng-if="userDetails.userId =='M001' || userDetails.userId =='E046' || userDetails.userId == 'E367' 
							|| userDetails.userId =='E868' || userDetails.userId =='E403' || userDetails.userId =='E582' || userDetails.userId == 'E414' 
							|| userDetails.userId =='E794' || userDetails.userId == 'E1427' "
									class="btn btn-success btn-m" ng-click="rvcReviewHOD(voyageCosting)"
									style="background-color: orange;border-color: orange;">RVC Review (HOD)</button>
							<button id="exportXl" type="button" ng-if="userDetails.userId =='M001' || userDetails.userId =='E046' 
							|| userDetails.userId == 'E402' || userDetails.userId == 'E1134' || userDetails.userId =='E403' || userDetails.userId =='E844' 
							|| userDetails.userId == 'E875' || userDetails.userId =='E868' || userDetails.userId == 'E414' || userDetails.userId == 'E367' || userDetails.userId =='E582' 
							|| userDetails.userId =='E794' || userDetails.userId == 'E1427'"
									class="btn btn-success btn-m" ng-click="rvcReviewCapt(voyageCosting)"
									style="background-color: orange;border-color: orange;">HOD Final Review</button>
							<button id="exportXl" type="button"  ng-if="userDetails.userId =='M001' || userDetails.userId =='E046' || userDetails.userId == 'E402' 
							|| userDetails.userId == 'E1134' || userDetails.userId == 'E403' || userDetails.userId =='E844' || userDetails.userId =='E875' 
							|| userDetails.userId =='E868' || userDetails.userId == 'E414' || userDetails.userId == 'E367' || userDetails.userId =='E582'
							|| userDetails.userId =='E794' || userDetails.userId == 'E1427' " 
									class="btn btn-success btn-m" ng-click="approveButton(voyageCosting)"
									style="background-color: blue;border-color: blue;">Approve Voyage</button>
						</div>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${export}')">
								<a id="voyCostXLExport" style="display: none"
									href={{voyageCosting.filePath}}
									download={{voyageCosting.fileName}}></a>
								<button id="exportXlOpt" type="button" 
									class="btn btn-success btn-m" ng-click="exportDataOpt()" ng-if="userDetails.userId !='E865'|| userDetails.userId !='E1441'"  
									ng-disabled="voyageCosting.isCheckOpt" style="background-color: #00cdc9;border-color: #00cdc9;">Export To Excel</button>
								<a id="voyCostXLExportOpt" style="display: none"
									href={{voyageCosting.filePathOpt}}
									download={{voyageCosting.fileNameOpt}}></a>
									
<!-- 									Optimizing RVC Export Excel Button -->

								<a id="voyCostXLExport" style="display: none"
									href={{voyageCosting.filePath}}
									download={{voyageCosting.fileName}}></a>
								<button id="exportXlOpt" type="button"
									class="btn btn-success btn-m" ng-click="exportDataOptimized()" ng-if="userDetails.userId =='M001'"  
									ng-disabled="voyageCosting.isCheckOpt" style="background-color: #00cdc9;border-color: #00cdc9;">Optimized Export To Excel</button>
								<a id="voyCostXLExportOpt" style="display: none"
									href={{voyageCosting.filePathOpt}}
									download={{voyageCosting.fileNameOpt}}></a>
									
<!-- 								<button id="exportXlOptOper" type="button" ng-if="userDetails.userId =='M001'||userDetails.userId =='E046'||userDetails.userId =='E403'||userDetails.userId =='E367'" -->
<!-- 									class="btn btn-success btn-m" ng-click="exportDataOpt('RVCOper')" -->
<!-- 									ng-disabled="voyageCosting.isCheckOpt" style="background-color: #ffb7c5;border-color: #00cdc9;">Export To Excel (Operations)</button> -->
								<a id="voyCostXLExportOptOper" style="display: none"
									href={{voyageCosting.filePathOpt}}
									download={{voyageCosting.fileNameOpt}}></a>
							</security:authorize>
							<button type="button" class="btn btn-danger"
								ng-click="refreshCosting()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">Refresh Costing</button>
							<button type="button" class="btn btn-success btn-m"
								ng-click="exportagencyTariffData()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">
								<i class="fa fa fa-file-excel-o zoom"></i> Export Agency Tariff
							</button>

							<button class="btn btn-info" type="reset" id="reset"
								data-ng-click="resetAll()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">
								<i class="fa fa-undo"></i> Reset
							</button>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button type="button" class="btn btn-success btn-m"
									ng-click="exportportTariffData()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">
									<i class="fa fa-refresh"></i>Export Port Tariff to Excel
								</button>
								<a id="tbPortExcelExport" style="display: none"
									href={{voyageCosting.filePath}}
									download={{voyageCosting.fileName}}></a>
								<!-- <a id="tbPortExcelExport" style="display: none"
									href="filePath/PortTariffDetails.xls"
									download="PortTariffDetails.xls"></a> -->
							</security:authorize>

							<security:authorize access="hasRole('${form_code}_${export}')">
								<button type="button" class="btn btn-primary btn-m"
									ng-click="exportTHCCost()" ng-disabled = "isTHCCostExporting">Export THC Cost To Excel</button>
								<div class="test"></div>
							</security:authorize>
							
							<br></br>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
							<button id="exportXl" type="button" ng-if="userDetails.userId =='M001'"
									class="btn btn-success btn-m" ng-click="exportData()"
									ng-disabled="voyageCosting.isCheck">Export To Excel(Old)</button>
							</security:authorize>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button type="button" class="btn btn-primary btn-m"
									ng-click="exportTHCCostTWF()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">Export TWF THC Cost To Excel</button>
								<div class="testTwf"></div>
							</security:authorize>

						</div>
					</div>
					
					<br>

					<div class="row">
						<div class="col-md-12">

							<button class="btn btn-primary" type="button"
								data-ng-click="exportExcel()"ng-disabled = "isExporting" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">
								<span class="fa fa-file-excel-o">Export T/S THC To Excel</span>
							
							</button>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button type="button" class="btn btn-primary btn-m"
									ng-click="exportSlotCost()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">Export SLOT Cost To Excel</button>

							</security:authorize>

							 <security:authorize access="hasRole('${form_code}_${approve}')">
								<button type="button" class="btn btn-primary btn-m"
									ng-click="voyageCostingRemarks(voyageCosting.voyageNo)" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">Voyage
									Costing Remarks</button>

							</security:authorize>

							<a id="tbagencyExcelExport" style="display: none"
								href={{voyageCosting.filePath}}
								download={{voyageCosting.fileName}}></a>
								<!-- 
								</a> <a id="tbagencyExcelExport" style="display: none"
								href="filePath/AgencyTariffDetails.xlsX"
								download="AgencyTariffDetails.xlsX"></a>
								 -->
						    <a id="containerExport" stype="display:none"
									href="filePath/THCBREAKUP.xls" download="THCBREAKUP.xls"></a>




							<!-- href="filePath/TerminalStevedore.xlsx" download="TerminalStevedore.xlsx" -->
							<%-- <security:authorize access="hasRole('${form_code}_${export}')">
         <button id="exportXl" type="button" class="btn btn-success btn-m" ng-click="exportData()">Export Tally</button>
       <a id="voyCostXLExport" style="display:none" href={{voyageCosting.filePath}} download={{voyageCosting.fileName}}></a>
         </security:authorize>
    
    <security:authorize access="hasRole('${form_code}_${export}')">
         <button id="exportXl" type="button" class="btn btn-success btn-m" ng-click="exportData()">Export Agency CRC</button>
       <a id="voyCostXLExport" style="display:none" href={{voyageCosting.filePath}} download={{voyageCosting.fileName}}></a>
         </security:authorize> --%>


							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-success btn-m"
									ng-click="exportTerminalstevedore()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">Stevedore,Tally &
									Agency CRC</button>
								<a id="terminalStevedore" style="display: none"
									href="filePath/TTA Report.xlsx" download="TTA Report.xlsx"></a>
							</security:authorize>

							<!--           <div class="col-md-12" style="
    /* padding-left: 27%; */
   /*  margin-top: -1.9%; */
    padding-right: 29%;
">
                    <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
        <span class="fa fa-file-excel-o"> Export Excel</span>
         <a id="containerExport" stype="display:none"
					href="filePath/THCBREAKUP.xls" download="THCBREAKUP.xls"></a>
					
					
       </button>   </div> -->
						</div>
					</div>
					<br>
					<div class="row">
						<div class="col-md-12">
						<security:authorize access="hasRole('${form_code}_${export}')">
						<button type="button" class="btn btn-success btn-m"
								ng-click="exportfrighttaxbreakupData()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">
								<i class="fa fa fa-file-excel-o zoom"></i> Fright Tax Breakup Export To Excel
						</button>
						
						 <button type="button" class="btn btn-success btn-m"
								ng-click="exportrebatebreakupData()" ng-if="userDetails.userId !='E865' || userDetails.userId !='E1441'">
								<i class="fa fa fa-file-excel-o zoom"></i> Rebate Calculation Breakup
						</button> 
						
						<button ng-if="userId == 'M001'" type="button" class="btn btn-danger btn-m"
								ng-click="openRvcClose()">Voyage RVC Close
						</button> 
						
						<!-- <button type="button" class="btn btn-success btn-m"
								ng-click="exportBunkerConsumptionData()">
								<i class="fa fa fa-file-excel-o zoom"></i> Bunker CONSUMPTION
						</button>  -->
						
						</security:authorize>
						
						<security:authorize access="hasRole('${form_code}_${unlock}')">  
						
						<button type="button" class="btn btn-success btn-m"
								ng-click="exportBunkerConsumptionData()" ng-disabled="voyageCosting.isCheckOpt" style="background-color: #00cdc9;border-color: #00cdc9;">
								<i class="fa fa fa-file-excel-o zoom"></i> Bunker Consumption
						</button> 
						
						</security:authorize> 
						
						<a id="tbfrighttaxExcelExport" style="display: none"
								href="filePath/Fright_tax_Breakup_Details.xlsx"
								download="Fright_tax_Breakup_Details.xlsx"></a>
								
						<!--  <a id="tbrebateExcelExport" style="display: none"
								href="filePath/Rebate_Calculation_Breakup_Details.xlsx"
								download="Rebate_Calculation_Breakup_Details.xlsx"></a>  -->
								
						<a id="tbrebateExcelExport" style="display: none"
									href={{voyageCosting.filePathrebatebreakup}}
									download={{voyageCosting.fileNamerebatebreakup}}></a>
								
						<!--  <a id="tbBunkerConsumptionExcelExport" style="display: none"
								href="filePath/Bunker_Consumption_Details.xlsx"
								download="Rebate_Calculation_Breakup_Details.xlsx"></a>  -->
								
						<a id="tbBunkerConsumptionExcelExport" style="display: none"
									href={{voyageCosting.filePathBunker}}
									download={{voyageCosting.fileNameBunker}}></a>
						
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="col-md-12" style="padding: 0px 30px;">
	<security:authorize access="hasRole('${form_code}_${export}')">
		<a class="btn btn-success btn-sm"
			href="feederhelpvideos/VoyageCosting_Guide.xlsx" download> Voyage
			Costing Guide </a>
	</security:authorize>
</div>