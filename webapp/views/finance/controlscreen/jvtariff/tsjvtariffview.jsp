<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <div class="table-responsive ">
    <table class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" >
    <thead class="dataTables-Main-Head">
      <tr class="active">
            <th colspan=2>JV Tariff No</th>
           <th  colspan=1>JV Tariff Date</th>
           <th colspan=2>Customer/Cust Category</th>          
           <th  colspan=1>Rate Type</th>
            <th  colspan=1>VESSEL</th>
             <th  colspan=1>VOYAGE</th>
              <th  colspan=1>Attached File</th>
          </tr>
      
     </thead>
         <tr ng-repeat-start="objTranslationItem in ljvTariffobj">
          
           <td colspan=2><span class="tool-tip-span">{{objTranslationItem.jvTariffNo}}</span></td>
           <td colspan=1><span class="tool-tip-span">{{objTranslationItem.dataOfIssues}}</span></td>
           <td colspan=2>
           <span >{{objTranslationItem.customerName}}</span>
           </td>
           <td colspan=1>
           <span class="tool-tip-span">{{objTranslationItem.jvType}}</span>
           </td>
           
            <td colspan=1>
           <span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
           </td>
            <td colspan=1>
           <span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
           </td>
            		<td colspan=1 class="borderclass"><span class="tool-tip-span" ng-repeat="(tIndex, filelist) in objTranslationItem.files">
					 
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>

											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<br>
							
						 
						</span></td>
          </tr>
          
                <tr class="active ">
       <th colspan=2 class="borderclass">Created By</th>
       <th colspan=2  class="borderclass">Created Date</th>
       <th colspan=2 class="borderclass">Modified By</th>
       <th colspan=2 class="borderclass">Modified Date</th>
       <th colspan=1 class="borderclass"></th> 
        
      </tr>
      
        <tr class=" " >
       <td colspan=2 class="borderclass">{{objTranslationItem.createdby}}</td>
       <td colspan=2  class="borderclass">{{objTranslationItem.createddt}}</td>
       <td colspan=2 class="borderclass">{{objTranslationItem.modifiedby}}</td>
       <td colspan=2 class="borderclass">{{objTranslationItem.modifieddt}}</td>
       <td colspan=1 class="borderclass"></td> 
        
      </tr>
           <tr ng-repeat-start="objTranstableItem in objTranslationItem.charges">
            <td colspan=11></td>
            </tr> 
           <tr class="active"  ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
           	<th colspan=1>Terms Of Shipment</th>   
           		<th colspan=1>SLOT</th>   
	       		<th colspan=1>SUB SLOT</th>     		
               <th colspan=1>POL</th>
               <th colspan=1>POT</th>
               <th colspan=1>FPOD</th>                     
                 
               <th colspan=1>VALID FROM</th>
               <th colspan=1>VALID TILL</th>
                 <th colspan=1>REMARKS</th>
                   
          </tr>
        
             <tr>
             	<td  colspan=1>{{objTransrowItem.termsofshipment}}</td> 
             	<td  colspan=1>{{objTransrowItem.sSlots}}</td> 
             		<td  colspan=1>{{objTransrowItem.subslot}}</td>
               <td  colspan=1>{{objTransrowItem.pol}}</td>
               
               <td colspan=1 class="borderclass"><span
							ng-repeat="(portIndex, pot) in objTransrowItem.potList"
							class="tool-tip-span"><b>POT {{portIndex+1}} - </b>

								{{pot}} <br> </span></td>
            <td  colspan=1>{{objTransrowItem.pod}}</td>
               <td  colspan=1>
                <span class="tool-tip-span">{{objTransrowItem.subValidFrom}}</span>
               </td>
               <td  colspan=1>
                <span class="tool-tip-span">{{objTransrowItem.subValidTo}}</span>
               </td>
              
              
                <td  colspan=1>
                <span class="tool-tip-span">{{objTransrowItem.remarks}}</span>
               </td>
              
              </tr>
              
               
             <tr class="active"
						ng-repeat-start="(handsonindex,objTranshandsonItem) in objTransrowItem.handson">
						<th ng-show="handsonindex!=0" colspan=3
							class="success borderclass">TYPE OF CHARGES
							({{objTransrowItem.heading[handsonindex]}}) JV TYPE -{{objTransrowItem.partnerList[handsonindex-1]}}</th>
						<th ng-show="handsonindex!=0" class="success borderclass">M20</th>
						<th ng-show="handsonindex!=0" class="success borderclass">M40</th>
						<th ng-show="handsonindex!=0" class="success borderclass">M45</th>
						<th ng-show="handsonindex!=0" class="success borderclass">D20</th>
						<th ng-show="handsonindex!=0" class="success borderclass">D40</th>
						<th ng-show="handsonindex!=0" class="success borderclass">D45</th>

						<th ng-show="handsonindex==0" colspan=3 class="danger borderclass">TYPE
							OF CHARGES ({{objTransrowItem.heading[handsonindex]}}) </th>
						<th ng-show="handsonindex==0" class="danger borderclass">M20</th>
						<th ng-show="handsonindex==0" class="danger borderclass">M40</th>
						<th ng-show="handsonindex==0" class="danger borderclass">M45</th>
						<th ng-show="handsonindex==0" class="danger borderclass">D20</th>
						<th ng-show="handsonindex==0" class="danger borderclass">D40</th>
						<th ng-show="handsonindex==0" class="danger borderclass">D45</th>
					</tr>

					<tr ng-repeat="objTranshandsonItem in objTranshandsonItem"
						ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
            objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0 ">
						<td class="width_20 borderclass" colspan=3 ><span
							class="tool-tip-span">{{objTranshandsonItem.Type}}</span></td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M20}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M40}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{
								objTranshandsonItem.D20}}</span></td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
						</td>
					</tr>
					   <tr ng-repeat-end></tr>     
                   <tr ng-repeat-end></tr>     
          <tr ng-repeat-end></tr>     
          <tr ng-repeat-end></tr> 
   </table>
    </div>
  </div>
    <div class="text-center">
    <button class="btn btn-Info" ng-click="cancel()" type="button">    Back
          </button>
              <security:authorize access="hasRole('F0342_${modify}')">
          <button class="btn btn-success" ng-click="saveAs()" type="button">    SaveAs      </button>
          </security:authorize>
              <button class="btn btn-warning" ng-click="print()" type="button">Print</button>  
                        </div>
       
  
  </div>
  </div>
  