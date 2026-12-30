<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
td {
	border: 1px solid #000 !important;
}
/* .scrollArea table th{
padding: 4px 15px !important;
} */
</style>
<div class="wrapper-md" ng-init="getDropdownvalue()">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.finance.transaction.freightmanifest">Transaction</a>
				</li>
				<li><a
					x-ui-sref="app.finance.transaction.freightmanifest.search">Voyage
						Costing</a></li>
			</ol>
		</div>
		<div class="panel-body">

			<div class="col-lg-6">

				<div>
					<h4>
						<b> Statement of Facts </b>
					</h4>
				</div>

				<table class="table table-bordered" width="100%" role="grid">

					<tr class="active">


					</tr>
					<tr>
						<td class="width_2">Sector</td>
						<td class="width_15">{{costing.sector}}</td>

					</tr>

					<tr>
						<td class="width_2">Vessel</td>
						<td class="width_15">{{costing.vessel}}</td>

					</tr>

					<tr>
						<td class="width_2">Voyage</td>
						<td class="width_15">{{costing.voyage}}</td>

					</tr>

					<tr>
						<td class="width_2">On-Hire</td>
						<td class="width_15">{{costing.onhireDate}}</td>

					</tr>


					<tr>
						<td class="width_2">Commencement</td>
						<td class="width_15">{{costing.commencement}}</td>

					</tr>



					<tr>
						<td class="width_2">Completion</td>
						<td class="width_15">{{costing.completion}}</td>

					</tr>

					<tr>
						<td class="width_2">Off Hire</td>
						<td class="width_15">{{costing.offhireDate}}</td>

					</tr>

					<tr>
						<td class="width_2">Off Hire End</td>
						<td class="width_15">{{costing.offhireEndDate}}</td>

					</tr>


				</table>


				<div>
					<h4>
						<b> R/V Days </b>
					</h4>
				</div>

				<table class="table table-bordered" width="100%" role="grid">

					<tr class="active">


					</tr>
					<tr>
						<td class="width_2">Proforma</td>
						<td class="width_15">{{costing.proformaDays}}</td>

					</tr>

					<tr>
						<td class="width_2">Actuals</td>
						<td class="width_15">{{costing.actualDays}}</td>

					</tr>

					<tr>
						<td class="width_2">Variance</td>
						<td class="width_15">{{costing.variance}}</td>

					</tr>

					<tr>
						<td class="width_2">Off Hire Days</td>
						<td class="width_15">{{costing.offHiredays}}</td>

					</tr>

				</table>

				<div>
					<h4>
						<b> Bunker Cost </b>
					</h4>
				</div>

				<table class="table table-bordered" width="100%" role="grid">

					<tr class="active">

						<th colspan=1 class="width_2"></th>
						<th colspan=4 class="width_15">PROFORMA</th>
						<th colspan=1 class="width_10">ACTUALS</th>
						<th colspan=1 class="width_10">VARIANCE</th>



					</tr>
					<tr>
						<td colspan=1 class="width_2">FO(HS) Bunker Cost</td>
						<td colspan=4 class="width_15">{{costing.fohsProforma}}</td>
						<td colspan=1 class="width_10">{{costing.fohsActual}}</td>
						<td colspan=1 class="width_10">{{((costing.fohsProforma*1)-(costing.fohsActual*1))|number:2}}</td>

					</tr>

					<tr>
						<td colspan=1 class="width_2">GO Bunker Cost</td>
						<td colspan=4 class="width_15">{{costing.goProforma}}</td>
						<td colspan=1 class="width_10">{{costing.goActual}}</td>
						<td colspan=1 class="width_10">{{((costing.goProforma*1)-(costing.goActual*1))|number:2}}</td>

					</tr>

					<tr>
						<td colspan=1 class="width_2">GO(LS) Bunker Cost</td>
						<td colspan=4 class="width_15">{{costing.golsProforma}}</td>
						<td colspan=1 class="width_10">{{costing.golsActual}}</td>
						<td colspan=1 class="width_10">{{((costing.golsProforma*1)-(costing.golsActual*1))|number:2}}</td>

					</tr>

					<tr>
						<td colspan=1 class="width_2">FO(VLS) Bunker Cost</td>
						<td colspan=4 class="width_15">{{costing.fovlsProforma}}</td>
						<td colspan=1 class="width_10">{{costing.fovlsActual}}</td>
						<td colspan=1 class="width_10">{{((costing.fovlsProforma*1)-(costing.fovlsActual*1))|number:2}}</td>

					</tr>

					<tr>
						<td colspan=1 class="width_2">Speed up Deductions</td>
						<td colspan=4 class="width_15">{{costing.speedProforma}}</td>
						<td colspan=1 class="width_10">{{costing.speedActual}}</td>
						<td colspan=1 class="width_10">{{((costing.speedProforma*1)-(costing.speedActual*1))|number:2}}</td>

					</tr>

					<tr>
						<td colspan=1 class="width_2">Off Hire Deductions</td>
						<td colspan=4 class="width_15">{{costing.offDeductProforma}}</td>
						<td colspan=1 class="width_10">{{costing.offDeductActual}}</td>
						<td colspan=1 class="width_10">{{((costing.offDeductProforma*1)-(costing.offDeductActual*1))|number:2}}</td>

					</tr>

					<tr>
						<td colspan=1 class="width_2">Net Bunker Cost</td>
						<td colspan=4 class="width_15">{{((costing.fohsProforma*1) +
							(costing.goProforma*1) + (costing.golsProforma*1) + (costing.fovlsProforma*1)
							- (costing.speedProforma*1) - (costing.offDeductProforma*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{((costing.fohsActual*1) +
							(costing.goActual*1) + (costing.golsActual*1) + (costing.fovlsActual*1) -
							(costing.speedActual*1) - (costing.offDeductActual*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.fohsProforma*1) +
							(costing.goProforma*1) + (costing.golsProforma*1) + (costing.fovlsProforma*1)
							- (costing.speedProforma*1) - (costing.offDeductProforma*1))
							-((costing.fohsActual*1) + (costing.goActual*1) + (costing.golsActual*1) +
							(costing.fovlsActual*1) - (costing.speedActual*1) -
							(costing.offDeductActual*1)))|number:2}}</td>

					</tr>

				</table>

				<div>
					<h4>
						<b> Vessel Particulars </b>
					</h4>
				</div>

				<table class="table table-bordered" width="100%" role="grid">

					<tr class="active">

						<th colspan=1 class="width_2">VESEL CAPACITY</th>
						<th colspan=4 class="width_15">Vessel Capacity@14</th>
						<th colspan=1 class="width_10">FO TYPE</th>
						<th colspan=1 class="width_10"></th>



					</tr>
					<tr>
						<td colspan=1 class="width_2">GRT</td>
						<td colspan=4 class="width_15">{{costing.grt}}</td>
						<td colspan=1 class="width_10">FO AT SEA</td>
						<td colspan=1 class="width_10">{{costing.foSea}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">NRT</td>
						<td colspan=4 class="width_15">{{costing.nrt}}</td>
						<td colspan=1 class="width_10">GO AT SEA</td>
						<td colspan=1 class="width_10">{{costing.goSea}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">LOA</td>
						<td colspan=4 class="width_15">{{costing.loa}}</td>
						<td colspan=1 class="width_10">FO IN PORT</td>
						<td colspan=1 class="width_10">{{costing.foPort}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">VOA</td>
						<td colspan=4 class="width_15">{{costing.voa}}</td>
						<td colspan=1 class="width_10">GO IN PORT</td>
						<td colspan=1 class="width_10">{{costing.goPort}}</td>
					</tr>

				</table>

			</div>

			<div class="col-lg-6">

				<div>
					<h4>
						<b> Charter Hire Cost </b>
					</h4>
				</div>

				<table class="table table-bordered" width="100%" role="grid">

					<tr class="active">

						<th colspan=1 class="width_2"></th>
						<th colspan=4 class="width_15">Per Day</th>
						<th colspan=1 class="width_10">PROFORMA</th>
						<th colspan=1 class="width_10">ACTUALS</th>
						<th colspan=1 class="width_10">VARIANCE</th>


					</tr>
					<tr>
						<td colspan=1 class="width_2">Charter Hire</td>
						<td colspan=4 class="width_15">{{costing.charterRate}}</td>
						<td colspan=1 class="width_10">{{costing.charterProforma}}</td>
						<td colspan=1 class="width_10">{{costing.charterActual}}</td>
						<td colspan=1 class="width_10">{{((costing.charterProforma*1)-(costing.charterActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">Off Hire Deductions</td>
						<td colspan=4 class="width_15"></td>
						<td colspan=1 class="width_10">{{costing.charterOffHireProforma}}</td>
						<td colspan=1 class="width_10">{{costing.charterOffHireActual}}</td>
						<td colspan=1 class="width_10">{{((costing.charterOffHireProforma*1)-(costing.charterOffHireActual*1))|number:2}}</td>
					</tr>


					<tr>
						<td colspan=1 class="width_2">Net Charter Hire</td>
						<td colspan=4 class="width_15"></td>
						<td colspan=1 class="width_10">{{((costing.charterProforma*1)-(costing.charterOffHireProforma*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{((costing.charterActual*1)-(costing.charterOffHireActual*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.charterProforma*1)-(costing.charterOffHireProforma*1))-((costing.charterActual*1)-(costing.charterOffHireActual*1)))|number:2}}</td>
					</tr>


				</table>


				<div>
					<h4>
						<b> Bunker Stock </b>
					</h4>
				</div>

				<table class="table table-bordered" width="100%" role="grid">

					<tr class="active">

						<th colspan=1 class="width_2"></th>
						<th colspan=4 class="width_15">FO(HS)</th>
						<th colspan=1 class="width_10">GO</th>
						<th colspan=1 class="width_10">GO(LS)</th>
						<th colspan=1 class="width_10">FO(VLS)</th>


					</tr>
					<tr>
						<td colspan=1 class="width_2">Opening Stock</td>
						<td colspan=4 class="width_15">{{costing.openFohs}}</td>
						<td colspan=1 class="width_10">{{costing.openGo}}</td>
						<td colspan=1 class="width_10">{{costing.openGols}}</td>
						<td colspan=1 class="width_10">{{costing.openFovls}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">Supplied</td>
						<td colspan=4 class="width_15">{{costing.supplyFohs}}</td>
						<td colspan=1 class="width_10">{{costing.supplyGo}}</td>
						<td colspan=1 class="width_10">{{costing.supplyGols}}</td>
						<td colspan=1 class="width_10">{{costing.supplyFovls}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">Closing Stock</td>
						<td colspan=4 class="width_15">{{costing.closeFohs}}</td>
						<td colspan=1 class="width_10">{{costing.closeGo}}</td>
						<td colspan=1 class="width_10">{{costing.closeGols}}</td>
						<td colspan=1 class="width_10">{{costing.closeFovls}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">Consumption</td>
						<td colspan=4 class="width_15">{{(((costing.openFohs*1)+costing.supplyFohs*1)-(costing.closeFohs*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.openGo*1)+costing.supplyGo*1)-(costing.closeGo*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.openGols*1)+costing.supplyGols*1)-(costing.closeGols*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.openFovls*1)+costing.supplyFovls*1)-(costing.closeFovls*1)|number:2)}}</td>
					</tr>



				</table>


				<div>
					<h4>
						<b> Operational Overhead </b>
					</h4>
				</div>

				<table class="table table-bordered" width="100%" role="grid">

					<tr class="active">

						<th colspan=1 class="width_2">Insurance & AWRP Cost</th>
						<th colspan=4 class="width_15">PROFORMA</th>
						<th colspan=1 class="width_10">ACTUALS</th>
						<th colspan=1 class="width_10">VARIANCE</th>

					</tr>
					<tr>
						<td colspan=1 class="width_2">Charterers Liability Cover</td>
						<td colspan=4 class="width_15">{{costing.clProforma}}</td>
						<td colspan=1 class="width_10">{{costing.clActual}}</td>
						<td colspan=1 class="width_10">{{((costing.clProforma*1)-(costing.clActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">AWRP</td>
						<td colspan=4 class="width_15">{{costing.awrpProforma}}</td>
						<td colspan=1 class="width_10">{{costing.awrpActual}}</td>
						<td colspan=1 class="width_10">{{((costing.awrpProforma*1)-(costing.awrpActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">EWRI</td>
						<td colspan=4 class="width_15">{{costing.ewriProforma}}</td>
						<td colspan=1 class="width_10">{{costing.ewriActual}}</td>
						<td colspan=1 class="width_10">{{((costing.ewriProforma*1)-(costing.ewriActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">KR</td>
						<td colspan=4 class="width_15">{{costing.krProforma}}</td>
						<td colspan=1 class="width_10">{{costing.krActual}}</td>
						<td colspan=1 class="width_10">{{((costing.krProforma*1)-(costing.krActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">LOH</td>
						<td colspan=4 class="width_15">{{costing.lohProforma}}</td>
						<td colspan=1 class="width_10">{{costing.lohActual}}</td>
						<td colspan=1 class="width_10">{{((costing.lohProforma*1)-(costing.lohActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">ARMED GUARDS</td>
						<td colspan=4 class="width_15">{{costing.armProforma}}</td>
						<td colspan=1 class="width_10">{{costing.armActual}}</td>
						<td colspan=1 class="width_10">{{((costing.armProforma*1)-(costing.armActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">Total</td>
						<td colspan=4 class="width_15">{{(((costing.clProforma*1)+(costing.awrpProforma*1)+(costing.ewriProforma*1)+(costing.krProforma*1)+(costing.lohProforma*1)+(costing.armProforma*1)))|number:2}}</td>
						<td colspan=1 class="width_10">{{((costing.clActual*1)+(costing.awrpActual*1)+(costing.ewriActual*1)+(costing.krActual*1)+(costing.lohActual*1)+(costing.armActual*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.clProforma*1)+(costing.awrpProforma*1)+(costing.ewriProforma*1)+(costing.krProforma*1)+(costing.lohProforma*1)+(costing.armProforma*1))-
							((costing.clActual*1)+(costing.awrpActual*1)+(costing.ewriActual*1)+(costing.krActual*1)+(costing.lohActual*1)+(costing.armActual*1)))|number:2}}</td>
					</tr>


					<tr>
						<td colspan=1 class="width_2">Miscellaneous</td>
						<td colspan=4 class="width_15">{{costing.miscProforma|number:2}}</td>
						<td colspan=1 class="width_10">{{costing.miscActual|number:2}}</td>
						<td colspan=1 class="width_10">{{((costing.miscProforma*1)-(costing.miscActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">CVE CHARGES</td>
						<td colspan=4 class="width_15">{{costing.cveProforma}}</td>
						<td colspan=1 class="width_10">{{costing.cveActual}}</td>
						<td colspan=1 class="width_10">{{((costing.cveProforma*1)-(costing.cveActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">SSR COST</td>
						<td colspan=4 class="width_15">{{costing.ssrProforma}}</td>
						<td colspan=1 class="width_10">{{costing.ssrActual}}</td>
						<td colspan=1 class="width_10">{{((costing.ssrProforma*1)-(costing.ssrActual*1))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">Total</td>
						<td colspan=4 class="width_15">{{((costing.miscProforma*1)+(costing.cveProforma*1)+(costing.ssrProforma*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{((costing.miscActual*1)+(costing.cveActual*1)+(costing.ssrActual*1))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.miscProforma*1)+(costing.cveProforma*1)+(costing.ssrProforma*1))
							-((costing.miscActual*1)+(costing.cveActual*1)+(costing.ssrActual*1)))|number:2}}</td>
					</tr>

					<tr>
						<td colspan=1 class="width_2">Net Operational Cost</td>
						<td colspan=4 class="width_15">{{(((costing.clProforma*1)+(costing.awrpProforma*1)+(costing.ewriProforma*1)+(costing.krProforma*1)+(costing.lohProforma*1)+(costing.armProforma*1))+
							((costing.miscProforma*1)+(costing.cveProforma*1)+(costing.ssrProforma*1)))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.clActual*1)+(costing.awrpActual*1)+(costing.ewriActual*1)+(costing.krActual*1)+(costing.lohActual*1)+(costing.armActual*1))+((costing.miscActual*1)+(costing.cveActual*1)+(costing.ssrActual*1)))|number:2}}</td>
						<td colspan=1 class="width_10">{{(((costing.clProforma*1)+(costing.awrpProforma*1)+(costing.ewriProforma*1)+(costing.krProforma*1)+(costing.lohProforma*1)+(costing.armProforma*1))
							+((costing.miscProforma*1)+(costing.cveProforma*1)+(costing.ssrProforma*1))
							-(((costing.clActual*1)+(costing.awrpActual*1)+(costing.ewriActual*1)+(costing.krActual*1)+(costing.lohActual*1)+(costing.armActual*1))
							+((costing.miscActual*1)+(costing.cveActual*1)+(costing.ssrActual*1))))|number:2}}</td>
					</tr>

				</table>

			</div>


			<div class="col-lg-6"></div>



			<!-- 	<div>
				<h4>
					<b> Port Performance & Port Cost </b>
				</h4>
			</div>

			<table class="table table-bordered" width="100%" role="grid">

				<tr class="active">


				</tr>
				<tr>
					
					
					<td colspan=1 class="width_2">PORT ROTATION</td>
					<td colspan=4 class="width_15"  ng-repeat-start="(tIndex, objTransrowItem) in pendingwpr.mainaccountRev"
					style="background-color: #d49f9f">{{costing.accountName}}</td>
					
					<td colspan=1 class="width_2">Arrived (EOSP)</td>
					<td colspan=4 class="width_15">{{costing.accountName}}</td>
					
					
					
					
					
				</tr>
				<tr ng-repeat-end></tr>


			</table> -->
				

		</div>
		
		<div class="form-actions">
			<button id="exportXlVC" type="button" class="btn btn-success btn-m"
							ng-click="exportVoyageCosting(pendingwpr.voyageId)">Voyage
							Costing Report</button>
						<a id="voyCostXLExport" 
							href={{voyageCosting.filePath}}
							download={{voyageCosting.fileName}}></a>
							
							
						<button  type="button" class="btn btn-danger" ng-click="refreshCosting()">Refresh Costing</button>
							
								</div>
	</div>
</div>

