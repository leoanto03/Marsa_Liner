<div class="wrapper-md">
  <div class="panel panel-default panel-default-form">
   <%@include file="/views/layout/panel-header-form.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
        <form class="form-horizontal" name="vesselInformationForm"  novalidate>
       <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-6">
           <fieldset>
            <!--  <div class="form-group" ng-if="vesselInformation.edit">
               <label class="col-md-4 control-label">
                Company Code
                <span style="color: red;">*</span>
               </label>
               <label class="col-md-1 control-label" >{{vesselInformation.disbursemnetCode}}</label>
             </div> -->
             
               <div class="form-group">
              <label class="col-md-4 control-label">Vessel
                  <span style="color: red;">*</span>
                 </label>
              <div class="col-md-5">
               <!-- <selectivity  list="vesselList" property="vesselInformation.vesselCode" id="vesselCode" object="tempDropDownObj"></selectivity> -->
                <selectivity  list="vesselList" property="vesselInformation.vesselCode" id="vessel_code"></selectivity>
              </div>
               </div>  
                    
           </fieldset>
           </div>
                </div>
 <div>
 <h4>Sea Consumption</h4>
 </div>  
  
 
    <div class="" >
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_05"></th>
            <th colspan=1 class="width_10 text-center">TCP Speed</th>
            <th colspan=1 class="width_10 text-center">ME Cons.</th>
            <th colspan=1 class="width_10 text-center">Aux1 Cons.</th>
            <th colspan=1 class="width_10 text-center">Aux1 Cons.</th>
            <th colspan=1 class="width_10 text-center">Aux1 Cons.</th>
            <th colspan=1 class="width_10 text-center">Per Reefer Cons.</th>
            <th colspan=1 class="width_10 text-center">Boiler</th>
            <th colspan=1 class="width_10 text-center">FO P/D</th>
            <th colspan=1 class="width_10 text-center">MGO</th>
            <!-- <th colspan=1 class="width_10 text-center">No.Of Reefer</th>
            <th colspan=1 class="width_10 text-center">No.Of Reefer(Up to 50%)</th>  -->           
            
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in vesselInformation.credittables">
         <tr>
             <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="tcpSpeed0{{trIndex}}" data-ng-model="row.tcpSpeed" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="meCons0{{trIndex}}" data-ng-model="row.meCons" ng-keyup= "doSum(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="aux1Cons0{{trIndex}}" data-ng-model="row.aux1Cons" ng-keyup= "doSum(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="aux2Cons0{{trIndex}}" data-ng-model="row.aux2Cons" ng-keyup= "doSum(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="aux3Cons0{{trIndex}}" data-ng-model="row.aux3Cons" ng-keyup= "doSum(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="noOfReefer0{{trIndex}}" data-ng-model="row.noOfReefer" ng-keyup= "doSum(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="boiler0{{trIndex}}" data-ng-model="row.boiler" ng-keyup= "doSum(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="fo0{{trIndex}}" data-ng-model="row.fo" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="mgo0{{trIndex}}" data-ng-model="row.mgo" required />
                 </div>
                </div>
             </td>             
             
                                                                                                        
             <!-- <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="noOfReefer0{{trIndex}}" data-ng-model="row.noOfReefer" required />
                 </div>
                </div>
             </td>
            
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="noOfReeferPercentage0{{trIndex}}" data-ng-model="row.noOfReeferPercentage" required />
                 </div>
                </div>
             </td> -->
            
       </tr>
       </tbody>
      </table>      
      <div class="padding-right-5" >
       <div class="col-xs-4"> 
           <button ng-click="addRow(vesselInformation.credittables)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeRow(vesselInformation.credittables)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
           </div>
                       
      </div> <!-- /padding-right-5 - /AddOrRmvebtn -->
 </div> 
 <br><br>
  <div>
 <h4>Port Consumption</h4>
 </div> 
 <div class="" >
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
<!--            
            <th colspan=1 class="width_10 text-center">TCP Speed</th>
            <th colspan=1 class="width_10 text-center">No.Of Reefer</th>
            <th colspan=1 class="width_10 text-center">No.Of Reefer(Up to 50%)</th>   -->
             <th colspan=1 class="width_05"></th>
            <th colspan=1 class="width_10 text-center">Aux1 Cons.</th>
            <th colspan=1 class="width_10 text-center">Aux2 Cons.</th>
            <th colspan=1 class="width_10 text-center">Aux3 Cons.</th>
            <th colspan=1 class="width_10 text-center">Per Reefer Cons.</th>
            <th colspan=1 class="width_10 text-center">Boiler</th>
            <th colspan=1 class="width_10 text-center">FO P/D</th>
            <th colspan=1 class="width_10 text-center">MGO</th>
                                  
            
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in vesselInformation.credittables1">
         <tr>
             <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
            <!-- <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="tcpSpeed0{{trIndex}}" data-ng-model="row.tcpSpeed" required />
                 </div>
                </div>
             </td>
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="noOfReefer0{{trIndex}}" data-ng-model="row.noOfReefer" required />
                 </div>
                </div>
             </td>
            
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="noOfReeferPercentage0{{trIndex}}" data-ng-model="row.noOfReeferPercentage" required />
                 </div>
                </div>
             </td> -->
             
<td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="aux1Cons0{{trIndex}}" data-ng-model="row.aux1Cons"  ng-keyup= "doSum1(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="aux2Cons0{{trIndex}}" data-ng-model="row.aux2Cons"  ng-keyup= "doSum1(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="aux3Cons0{{trIndex}}" data-ng-model="row.aux3Cons"  ng-keyup= "doSum1(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="noOfReefer0{{trIndex}}" data-ng-model="row.noOfReefer"  ng-keyup= "doSum1(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="boiler0{{trIndex}}" data-ng-model="row.boiler"  ng-keyup= "doSum1(row)" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="fo0{{trIndex}}" data-ng-model="row.fo" required />
                 </div>
                </div>
             </td>
             
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="mgo0{{trIndex}}" data-ng-model="row.mgo" required />
                 </div>
                </div>
             </td> 
                          
            
       </tr>
       </tbody>
      </table>      
      <div class="padding-right-5" >
       <div class="col-xs-4"> 
           <button ng-click="addRow(vesselInformation.credittables1)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeRow1(vesselInformation.credittables1)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
           </div>
                       
      </div> <!-- /padding-right-5 - /AddOrRmvebtn -->
 </div> 
 
                  <br>   
       <div class="form-actions">
         <div class="row">
           <div class="col-md-12">    
              <button  class="btn btn-success" type="submit" ng-if="isEdit=='false'" ng-click="submit(disbursementAccountForm)" ng-if="!vesselInformation.edit" >
                  <i class="fa fa-plus"></i>
               Save
              </button>      
           <button class="btn btn-info" type="reset"  ng-if="isEdit=='false'"  >
               <i class="fa fa-undo"></i>
               Reset
              </button>      
              <button class="btn btn-success" type="submit"  ng-if="isEdit=='true'" ng-click="submit(disbursementAccountForm)" >
               <i class="fa fa-save"></i>
               Update
              </button>  
              
              <button class="btn btn-danger" type="reset"   ng-click="cancel()">
               <i class="fa fa-close"></i>
               Cancel
              </button>       
           </div>
         </div>
       </div>
       </form>
        </div>
    </div>
</div>
      
