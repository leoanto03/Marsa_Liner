<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<form name="vesselWiseSummaryForm" role="form"></form>
		<div class="panel-body">
			<div class="table-responsive">

				<table
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid">

					<thead class="dataTables-Main-Head">
						<tr class="active">

							<th rowspan=2>Voyage</th>
							<th rowspan=2>POL</th>
							<th rowspan=2>POD</th>
							<th rowspan=2>FPOD</th>
							<th rowspan=2>CUSTOMER</th>
							<th rowspan=2>SlotA/C</th>
							<th rowspan=2>SAILING DATE</th>
							<th rowspan=2>INVOICE NO</th>
							<th rowspan=2>QUOTATION NO</th>
							<th rowspan=2>SURCHARGE NAME</th>
							<th rowspan=2>M20 Qty</th>
							<th rowspan=2>M40 Qty</th>
							<th rowspan=2>M45 Qty</th>
							<th rowspan=2>D20 Qty</th>
							<th rowspan=2>D40 Qty</th>
							<th rowspan=2>D45 Qty</th>
							<th rowspan=2>M20 Rate</th>
							<th rowspan=2>M40 Rate</th>
							<th rowspan=2>M45 Rate</th>
							<th rowspan=2>D20 Rate</th>
							<th rowspan=2>D40 Rate</th>
							<th rowspan=2>D45 Rate</th>
							<th rowspan=2>TOTAL TEUS MTY</th>
							<th rowspan=2>TOTAL TEUS LADEN</th>
							<th rowspan=2>TOTAL MTY RATE ( AS PER QUOTATION )</th>
							<th rowspan=2>TOTAL LADEN RATE ( AS PER QUOTATION )</th>
							<th rowspan=2>TOTAL Revenue as per quotation</th>
							<th rowspan=2>TOTAL INVOICED AMOUNT</th>
							<th rowspan=2>CreditNote No</th>
							<th rowspan=2>CreditNote Amt</th>
							<th rowspan=2>DebitNote No</th>
							<th rowspan=2>DebitNote Amt</th>
						</tr>

					</thead>
					<tr ng-repeat="objTranslationItem in reportData">

						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.voyage}}</span></td>
						<td colspan=1><span class="tool-tip-span"
							ng-if="reportData[$index].pol != reportData[$index-1].pol">{{objTranslationItem.pol}}</span></td>
						<td colspan=1><span class="tool-tip-span"
							ng-if="reportData[$index].pod != reportData[$index-1].pod">{{objTranslationItem.pod}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span"
							ng-if="reportData[$index].fpod != reportData[$index-1].fpod">{{objTranslationItem.fpod}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.mlo}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.slotac}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.sailingdate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.invoiceNo}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.quotation}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.surcharge}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.m20qty}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.m40qty}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.m45qty}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.d20qty}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.d40qty}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.d45qty}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.m20rate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.m40rate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.m45rate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.d20rate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.d40rate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.d45rate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.emptyteus}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.ladenteus}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.emptyrate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.ladenrate}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.revenue}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.invoiceAmt}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.creditNo}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.creditAmt}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.debitNo}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.debitAmt}}</span></td>


					</tr>



					<tr>

						<td colspan=22 class="text-center"><b>Total</b></td>
						<td colspan=1><span class="tool-tip-span">{{reportData|sumByKey:'emptyteus'}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{reportData|sumByKey:'ladenteus'}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{reportData|sumByKey:'emptyrate'}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{reportData|sumByKey:'ladenrate'}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{reportData|sumByKey:'revenue'}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{reportData|sumByKey:'invoiceAmt'}}</span></td>
						<td colspan=1><span class="tool-tip-span"></span></td>
						<td colspan=1><span class="tool-tip-span">{{reportData|sumByKey:'creditAmt'}}</span></td>
						<td colspan=1><span class="tool-tip-span"></span></td>
						<td colspan=1><span class="tool-tip-span">{{reportData|sumByKey:'debitAmt'}}</span></td>
					</tr>


					<tr>

						<td colspan=31 class="text-center"><b> per Empty Cost</b></td>
						<td colspan=2><span class="tool-tip-span text-center">{{reportData|sumByEmpty}}</span></td>

					</tr>

					<tr>

						<td colspan=31 class="text-center"><b> per Laden Cost</b></td>                                    
						<td colspan=2><span class="tool-tip-span text-center">{{reportData|sumByLaden}}</span></td>

					</tr>
					<tr>

						<td colspan=31 class="text-left"><b> General Invoice Details</b></td>                                    

					</tr>
				
						<tr ng-repeat="objTranslationItem1 in reportData.gidtl">
	
	<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.voyage}}</span></td>
						<td colspan=1><span class="tool-tip-span"
							ng-if="reportData[$index].pol != reportData[$index-1].pol">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span"
							ng-if="reportData[$index].pod != reportData[$index-1].pod">{{}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span"
							ng-if="reportData[$index].fpod != reportData[$index-1].fpod">{{}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.mloName}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.id}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.subject}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.text1}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{}}</span></td>
	
						<!-- <td colspan=1 class="text-left"><b> General Invoice Details</b></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.customer}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.invoiceNum}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.bcAmount}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem1.subject}}</span></td>
						 -->

					</tr>
				</table>
			</div>
			<div class="text-center" ng-show="reportData.length==0">
				<form class="form-horizontal">
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="form-group">
									<h4>
										<label class="col-md-12 control-label text-center"> No
											Record Found</label>
									</h4>

								</div>
							</fieldset>
						</div>
					</div>
				</form>

			</div>
		</div>
		<div class="text-center">
			<button class="btn btn-danger" ng-click="cancel()" type="button">
				Close</button>
			<button id="exportXl" class="btn btn-success"
				data-ng-click="excel(vesselWiseSummaryForm,reportData);"
				type="button">
				<i class="fa fa-print"></i> Export Excel
			</button>
		</div>
		</form>
	</div>
</div>

