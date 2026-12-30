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
							<th colspan=1>Quotation No</th>
							<th colspan=1>Type</th>
							<th colspan=1>Customer</th>
							<th colspan=2>Contract Type</th>
							<th colspan=2>Currency</th>
							<th colspan=1>DF Teus</th>
							<th colspan=1>DF Weight</th>
							<th colspan=1>DF Rate</th>
							<th colspan=1>DF Amount</th>
							<th colspan=1>DF Type</th>
							<th colspan=1>Remarks</th>
							<th colspan=1>Slot Operator</th>
							<th colspan=1>Attached Files</th>
						</tr>
					</thead>
					<tr ng-repeat-start="objTranslationItem in lQuotationobj">
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.type}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.customerName}}</span>
						</td>
						<td colspan=2><span class="tool-tip-span">{{objTranslationItem.option}}</span>
						</td>
						<td colspan=2><span class="tool-tip-span">{{objTranslationItem.currency}}</span>
						</td>
						<!-- <td colspan=1>
       <span class="tool-tip-span">{{testpol}}</span>
      </td>
      <td colspan=1>
       <span class="tool-tip-span">{{testpod}}</span>
      </td>  -->
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfTeus}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfWeight}}</span>
						</td>

						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfRate}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dfAmount}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.dftype}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.remarks}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.mloName}}</span>
						</td>
<!-- 						<td colspan=1><span class="tool-tip-span" -->
<!-- 							ng-repeat="filelist in lQuotationobj.files  track by $index"> -->

<!-- 								<a id="tbnewExport{{$index}}" style="display: none" -->
<!-- 								href="{{filePathdata}}/{{link}}" download="{{link}}"></a> -->

<!-- 								{{$index+1}} ) <a ng-click="downloadNewFile($index)" -->
<!-- 								style="color: green">{{link}}</a> <br> -->


<!-- 						</span></td> -->
						<td colspan=1><span class="tool-tip-span"
							ng-repeat="(tIndex, filelist) in lQuotationobj.files">

								<a id="tbnewExport{{tIndex}}" style="display: none"
								href="{{filePathdata}}/{{filelist.filename}}" download="{{filelist.filename}}"></a>

								{{tIndex+1}} ) <a ng-click="downloadNewFile($index)"
								style="color: green">{{filelist.filename}}</a> <br>


						</span></td>
					</tr>
					<tr class="active">
						<th colspan=1>Vessel</th>
						<th colspan=1>Voyage</th>
						<th colspan=1>Sailing Date</th>
						<th colspan=2>Payer</th>
						<th colspan=1>Start Port</th>
						<th colspan=1>End Port</th>
						
					</tr>
					<tr>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.vesselId}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.sailingDate}}</span>
						</td>
						<td colspan=2><span class="tool-tip-span">{{objTranslationItem.payername}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.pol}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.pod}}</span>
						</td>
						
					</tr>

					<tr class="active"
						ng-repeat-start="objTransrowItem in objTranslationItem.chargesDetails">
						<th colspan=7>SERVICE</th>
						<th colspan=1>FROM PORT</th>
						<th colspan=1>TO PORT</th>
						<!-- <th colspan=1>EXCESS VOL.</th> -->
						<th colspan=1>VALID FROM</th>
						<th colspan=1>VALID TILL</th>
						<th colspan=2>REMARKS</th>
						<th colspan=1>DF RATE/TEUS</th>
					</tr>
					<tr>
						<td colspan=7>{{objTransrowItem.sectorCode}}</td>
						<td colspan=1>{{objTransrowItem.pol}}</td>
						<td colspan=1>{{objTransrowItem.pod}}</td>

						<!-- <td colspan=1>
       <span class="tool-tip-span">{{objTransrowItem.exvol}}</span>
      </td> -->
						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
						</td>
						<td colspan=2><span class="tool-tip-span">{{objTransrowItem.remarks}}</span>
						</td>
						<td colspan=2><span class="tool-tip-span">{{objTransrowItem.dftues}}</span>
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
						<td class="width_6"><span class="tool-tip-span">{{
								objTranshandsonItem.D20}}</span></td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
						</td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
						</td>
					</tr>

					<tr class="active">
						<th colspan=7>TYPE</th>
						<th>Weight</th>
					</tr>
					<tr
						ng-repeat="objTranshandsonItem in objTransrowItem.handsonweight"
						ng-show="objTranshandsonItem.weight!=0.0">
						<td class="width_20" colspan=7><span class="tool-tip-span">{{objTranshandsonItem.Type}}</span>
						</td>
						<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.weight}}</span>
						</td>
					</tr>

					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
				</table>
			</div>
		</div>
	
										
										
		
				<div class="text-center">
				
		<button class="btn btn-success" type="button" 
											ng-click="saveAs()">
											<i class="fa fa-save"></i> Save As
										</button>
			<button class="btn btn-danger" ng-click="cancel()" type="button">Close</button>
		</div>
	</div>
</div>
