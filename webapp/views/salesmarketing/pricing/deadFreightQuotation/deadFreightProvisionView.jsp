<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<div class="table-responsive ">
				<table
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid">
					<thead class="dataTables-Main-Head">
						<tr class="active">
							<th colspan=1>Provision No</th>
							<th colspan=1>DF Type</th>
							<th colspan=1>Customer</th>
							<th colspan=1>Service</th>
							<th colspan=1>Vessel</th>
							<th colspan=1>Voyage</th>
							<th colspan=1>Payer</th>
							<th colspan=1>Currency</th>
							<th colspan=1>DF Terms</th>
							<th colspan=1>DF Quantity</th>
<!-- 							<th colspan=1>DF Weight</th> -->
							<th colspan=1>DF Rate</th>
							<th colspan=1>DF Amount</th>
<!-- 							<th colspan=1>Remarks</th> -->
							<th colspan=1>Valid From</th>
							<th colspan=1>Valid Till</th>
							<th colspan=1>Attachement</th>
						</tr>
					</thead>
					<tr ng-repeat-start="objTranslationItem in lQuotationobj">
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dftype}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.customerName}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.service}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.vesselId}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.voyage}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.payerName}}</span></td>

						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.currency}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.option}}</span>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfTeus}}</span>
						</td>
<!-- 						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfWeight}}</span> -->
<!-- 						</td> -->

						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfRate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfAmount}}</span>
						</td>
						<!-- <td colspan=1><span class="tool-tip-span">{{objTranslationItem.dftype}}</span>
						</td> -->
<!-- 						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.remarks}}</span> -->
<!-- 						</td> -->
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.validFrom}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.validTill}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span"
							ng-repeat="(tIndex, filelist) in lQuotationobj.files">

								<a id="tbnewExport{{tIndex}}" style="display: none"
								href="{{filePathdata}}/{{filelist.filename}}" download="{{filelist.filename}}"></a>

								{{tIndex+1}} ) <a ng-click="downloadNewFile($index)"
								style="color: green">{{filelist.filename}}</a> <br>


						</span></td>

					</tr>
					<!-- <tr class="active">
						<th colspan=1>Vessel</th>
						<th colspan=1>Voyage</th>
						<th colspan=1>Sailing Date</th>
						<th colspan=2>Payer</th>
						<th colspan=1>Start Port</th>
					</tr>
					<tr>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.vesselId}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.voyage}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.sailingDate}}</span>
						</td>
						<td colspan=2><span class="tool-tip-span">{{objTransrowItem.payername}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.pol}}</span>
						</td>
					</tr> -->

					<tr class="active"
						ng-repeat-start="objTransrowItem in objTranslationItem.chargesDetails">

						<th colspan=3>Service</th>
						<th colspan=1>POL ISO</th>
						<th colspan=1>POD ISO</th>
						<th colspan=1>From Port</th>
						<th colspan=1>To Port</th>
<!-- 						<th colspan=2>Remarks</th> -->
						<!-- 						<th colspan=1>Valid from</th> -->
						<!-- 						<th colspan=1>Valid Till</th> -->
						<!-- <th colspan=1>DF Quantity</th> -->
						<th colspan=1>Allocation</th>
						<th colspan=1>Weight Per TEU</th>
						<th colspan=1>LDN RATE</th>
						<th colspan=1>MTY RATE</th> 
						
					</tr>
					<tr>
						
						<td colspan=3>{{objTransrowItem.sectorCode}}</td>
						<td colspan=1>{{objTransrowItem.polIso}}</td>
						<td colspan=1>{{objTransrowItem.podIso}}</td>
						<td colspan=1>{{objTransrowItem.pol}}</td>
						<td colspan=1>{{objTransrowItem.pod}}</td>
<!-- 						<td colspan=2><span class="tool-tip-span">{{objTranslationItem.premarks}}</span> -->
<!-- 						</td> -->

						<!-- 						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.validFrom}}</span> -->
						<!-- 						</td> -->
						<!-- 						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.validTill}}</span> -->
						<!-- 						</td> -->
						<!-- <td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfTeus}}</span>
						</td> -->
						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.alloctw}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.dfptw}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.ldnRate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.mtyRate}}</span>
						</td> 
						
					</tr>
					<tr class="active">
						<th colspan=7>TYPE OF CHARGES</th>
						<th>M20</th>
						<th>M40</th>
						<th>M45</th>
						<th>D20</th>
						<th>D40</th>
						<th>D45</th>
					</tr>
					<tr ng-repeat="objTranshandsonItem in objTransrowItem.handson"
						ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
           				 objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0 ">
						<td class="width_20" colspan=7><span class="tool-tip-span">{{objTranshandsonItem.Type}}</span>
						</td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.M20}}</span>
						</td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.M40}}</span>
						</td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
						</td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.D20}}</span>
						</td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
						</td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
						</td>
					</tr>



					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
				</table>
			</div>
		</div>




		<div class="text-center">

			<button class="btn btn-success" type="button" ng-click="saveAs()">
				<i class="fa fa-save"></i> Save As
			</button>
			<button class="btn btn-danger" ng-click="cancel()" type="button">Close</button>
		</div>
	</div>
</div>
