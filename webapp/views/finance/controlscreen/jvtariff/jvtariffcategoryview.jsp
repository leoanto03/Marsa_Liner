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
           <th colspan=2>JV Partner</th>          
           <th  colspan=1>JV Category</th>
            <th  colspan=1>VESSEL</th>
             <th  colspan=1>VOYAGE</th>
          </tr>
      
     </thead>
         <tr ng-repeat-start="objTranslationItem in ljvTariffobj">
          
           <td colspan=2><span class="tool-tip-span">{{objTranslationItem.jvTariffNo}}</span></td>
           <td colspan=1><span class="tool-tip-span">{{objTranslationItem.dataOfIssues}}</span></td>
           <td colspan=2>
           <span >{{objTranslationItem.jvPartnerName}}</span>
           </td>
           <td colspan=1>
           <span class="tool-tip-span">{{objTranslationItem.jvCategory}}</span>
           </td>
           
            <td colspan=1>
           <span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
           </td>
            <td colspan=1>
           <span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
           </td>
           
          </tr>
           <tr ng-repeat-start="objTranstableItem in objTranslationItem.charges">
            <td colspan=10></td>
            </tr> 
           <tr class="active"  ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
           
          <th colspan=2>SECTOR</th>
               <th colspan=2>FROM PORT</th>
               <th colspan=1>TO PORT</th>                     
                 
               <th colspan=1>VALID FROM</th>
               <th colspan=2>VALID TILL</th>
          </tr>
        
             <tr>
               <td  colspan=2>{{objTransrowItem.sector}}</td>
               <td  colspan=2>{{objTransrowItem.pol}}</td>
               <td  colspan=1>{{objTransrowItem.pod}}</td>
               
            
               <td  colspan=1>
                <span class="tool-tip-span">{{objTransrowItem.subValidFrom}}</span>
               </td>
               <td  colspan=2>
                <span class="tool-tip-span">{{objTransrowItem.subValidTo}}</span>
               </td>
              </tr>
              
               
               <tr class="active">
                   <th colspan=2>TYPE OF CHARGES</th>
                   <th>M20</th>
                   <th>M40</th>
                   <th>M45</th>
                   <th>D20</th>
                   <th>D40</th>
                   <th>D45</th>                   
                           
                  </tr>
            <tr  ng-repeat="objTranshandsonItem in objTransrowItem.handson" 
                   ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
            objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0 ">
                   <td class="width_20" colspan=2> <span class="tool-tip-span">{{objTranshandsonItem.Type}}</span></td>
                   <td class="width_6"> <span class="tool-tip-span">{{objTranshandsonItem.M20}}</span></td>
                   <td class="width_6"> <span class="tool-tip-span">{{objTranshandsonItem.M40}}</span></td>
                   <td class="width_6">
                    <span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
                   </td>
                   <td class="width_6">
                    <span class="tool-tip-span">{{ objTranshandsonItem.D20}}</span>
                   </td>
                   <td class="width_6">
                    <span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
                   </td>
                   <td class="width_6">
                    <span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
                   </td>
                 
                 
                  </tr>
                   <tr ng-repeat-end></tr>     
          <tr ng-repeat-end></tr>     
          <tr ng-repeat-end></tr> 
   </table>
    </div>
  </div>
    <div class="text-center">
                          <button class="btn btn-Info" ng-click="cancel()" type="button">    Close
          </button>
                        </div>
       
  
  </div>
  </div>
  