<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>


		<div class="panel-body">
			<div class="table-responsive text-center">
				<table
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid">
					<thead class="dataTables-Main-Head">
						<tr class="active">
							<th colspan=5>Swap No</th>
							<th colspan=5>Swap Options</th>

							<th colspan=5>FROM DATE</th>
							<th colspan=5>TO DATE</th>
							<th colspan=5>Vessel Operator</th>
							<th colspan=5>Week</th>
						</tr>

					</thead>


					<tr ng-repeat-start="objTranslationItem in lSwapDeclarationBeanobj">

						<td colspan=5><span class="tool-tip-span">{{objTranslationItem.swapNo}}</span></td>
						<td colspan=5><span class="tool-tip-span"
							ng-if="objTranslationItem.swapOption=='P'">POL-POD Wise</span> <span
							class="tool-tip-span" ng-if="objTranslationItem.swapOption=='L'">Leg
								Wise</span> <span class="tool-tip-span"
							ng-if="objTranslationItem.swapOption=='R'">Round Voyage</span> <span
							class="tool-tip-span" ng-if="objTranslationItem.swapOption=='S'">Sector
								Wise</span></td>
						<td colspan=5><span class="tool-tip-span">{{objTranslationItem.validFrom}}</span></td>
						<td colspan=5><span>{{objTranslationItem.validTo}}</span></td>

						<td colspan=5><span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
						<td colspan=5><span class="tool-tip-span">{{objTranslationItem.week}}</span>
						</td>

					</tr>

					<tr ng-repeat-end></tr>
				</table>
				<br> <label class="col-md-7 control-label text-center"><b>SWAP
						PARTNER</b></label> <label class="col-md-5 control-label text-center"><b>MARSALINER</b></label>
				<div class="row">
					<div class="col-md-7">
						<table
							class="table table-striped table-bordered table-hover dataTable no-footer"
							width="100%" role="grid">
							<thead class="dataTables-Main-Head">
								<tr class="active">
									<th>Shipment</th>
									<th>Sector</th>
									<th>MARSALINER Voyage</th>
									<th>POL</th>
									<th>POD</th>
									<th>LEG</th>
									<th>SLOT</th>
									<th>MARSALINER Vol</th>
									<th>Excess Rate</th>
									<th>DG</th>
									<th>RF</th>
								</tr>
							</thead>
							<tbody
								data-ng-repeat="objTransrowItem in lSwapDeclarationBeanobj[0].charges[0].chargesDetails">
								<tr>
									<td>{{objTransrowItem.shipment}}</td>
									<td>{{objTransrowItem.sector}}</td>
									<td>{{objTransrowItem.ssfVoyage}}</td>
									<td>{{objTransrowItem.pol}}</td>
									<td>{{objTransrowItem.pod}}</td>
									<td><span class="tool-tip-span"
										ng-if="objTransrowItem.legselect=='wb'">West Bound(WB)</span>
										<span class="tool-tip-span"
										ng-if="objTransrowItem.legselect=='eb'">East Bound(EB)</span>
										<span class="tool-tip-span"
										ng-if="objTransrowItem.legselect=='nb'">North Bound(NB)</span>
										<span class="tool-tip-span"
										ng-if="objTransrowItem.legselect=='sb'">South Bound(SB)</span></td>
									<td>{{objTransrowItem.slotshortname}}</td>
									<td>{{objTransrowItem.gfsVol}}</td>
									<td>{{objTransrowItem.excessRate}}</td>
									<td>{{objTransrowItem.dg}}</td>
									<td>{{objTransrowItem.rf}}</td>
								</tr>
								<tr
									data-ng-if="objTransrowItem.handson.length > 0 && objTransrowItem.handson">
									<th colspan=4>TYPE OF CHARGES (SWAP PARTNER)</th>
									<th colspan=2>M20</th>
									<th colspan=2>M40</th>
									<th colspan=2>D20</th>
									<th colspan=2>D40</th>
								</tr>
								<tr
									data-ng-if="objTransrowItem.handson.length > 0 && objTransrowItem.handson"
									data-ng-repeat="objTransrowItemNew in objTransrowItem.handson">
									<td colspan=4>{{objTransrowItemNew.Type}}</td>
									<td colspan=2>{{objTransrowItemNew.M20}}</td>
									<td colspan=2>{{objTransrowItemNew.M40}}</td>
									<td colspan=2>{{objTransrowItemNew.D20}}</td>
									<td colspan=2>{{objTransrowItemNew.D40}}<br></td>
								</tr>
							</tbody>
						</table>
					</div>
					<div class="col-md-5">
						<table
							class="table table-striped table-bordered table-hover dataTable no-footer"
							width="100%" role="grid">
							<thead class="dataTables-Main-Head">
								<tr class="active">
									<th colspan=1>Swap Sector</th>
									<th colspan=2>Swap Voyage</th>
									<th colspan=1>Swap Vol</th>
									<th colspan=1>Swap WT</th>
								</tr>

							</thead>

							<tbody
								data-ng-repeat="objTransrowItemNewGfs in lSwapDeclarationBeanobj[0].charges[0].chargesDetailsNew">
								<tr>
									<td colspan=1>{{objTransrowItemNewGfs.swapSector}}</td>
									<td colspan=2>{{objTransrowItemNewGfs.swapVoyage}}</td>
									<td colspan=1>{{objTransrowItemNewGfs.swapvol}}</td>
									<td colspan=1>{{objTransrowItemNewGfs.swapWT}}</td>
								</tr>
								<tr
									data-ng-if="objTransrowItemNewGfs.handsonnew.length > 0 && objTransrowItemNewGfs.handsonnew">
									<th>TYPE OF CHARGES (MARSALINER)</th>
									<th>M20</th>
									<th>M40</th>
									<th>D20</th>
									<th>D40</th>
								</tr>
								<tr
									data-ng-if="objTransrowItemNewGfs.handsonnew.length > 0 && objTransrowItemNewGfs.handsonnew"
									data-ng-repeat="objTransrowItemNewNew in objTransrowItemNewGfs.handsonnew">
									<td>{{objTransrowItemNewNew.TypeGFS}}</td>
									<td>{{objTransrowItemNewNew.M20GFS}}</td>
									<td>{{objTransrowItemNewNew.M40GFS}}</td>
									<td>{{objTransrowItemNewNew.D20GFS}}</td>
									<td>{{objTransrowItemNewNew.D40GFS}}<br><br></td>
								</tr>
							</tbody>

						</table>
					</div>
				</div>
			</div>
		</div>
		<div class="text-center">
			<button class="btn btn-Info" ng-click="cancel()" type="button">
				Close</button>
		</div>


	</div>
</div>
